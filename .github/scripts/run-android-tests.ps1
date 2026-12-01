param(
    [scriptblock]$RunTests = { Invoke-Checked 'mvn.cmd' @('--batch-mode', 'clean', 'test') }
)

$ErrorActionPreference = 'Stop'

function Invoke-Checked($command, $arguments) {
    & $command @arguments
    if ($LASTEXITCODE -ne 0) {
        throw "$command failed with exit code $LASTEXITCODE."
    }
}

function Test-AppiumReady {
    try {
        $status = Invoke-RestMethod -Uri 'http://127.0.0.1:4723/status' -TimeoutSec 3
        return $status.value.ready -eq $true
    } catch {
        return $false
    }
}

$sdk = $env:ANDROID_HOME
if (-not $sdk) { $sdk = $env:ANDROID_SDK_ROOT }
if (-not $sdk) { $sdk = Join-Path $env:LOCALAPPDATA 'Android\Sdk' }
$env:ANDROID_HOME = $sdk
$adb = Join-Path $sdk 'platform-tools\adb.exe'
$emulator = Join-Path $sdk 'emulator\emulator.exe'
$devices = [ordered]@{ '5554' = $env:AVD_5554; '5556' = $env:AVD_5556 }
$startedEmulators = @{}
$appium = $null
New-Item -ItemType Directory -Path logs -Force | Out-Null

try {
    $availableAvds = Invoke-Checked $emulator @('-list-avds')
    Invoke-Checked $adb @('start-server')
    $connected = Invoke-Checked $adb @('devices')

    foreach ($port in $devices.Keys) {
        $avd = $devices[$port]
        $serial = "emulator-$port"
        if ($availableAvds -cnotcontains $avd) {
            throw "AVD '$avd' for $serial is missing. Available AVDs: $($availableAvds -join ', ')."
        }
        if ($connected -match "^$serial\s") { continue }

        $startedEmulators[$serial] = Start-Process -FilePath $emulator -PassThru -WindowStyle Hidden `
            -ArgumentList @('-avd', ('"{0}"' -f $avd), '-port', $port, '-memory', $env:EMULATOR_RAM_MB, '-no-window', '-no-audio', '-no-snapshot') `
            -RedirectStandardOutput "logs/$serial.out.log" -RedirectStandardError "logs/$serial.err.log"
    }

    foreach ($port in $devices.Keys) {
        $serial = "emulator-$port"
        $deadline = (Get-Date).AddMinutes(5)
        do {
            $online = (Invoke-Checked $adb @('devices')) -match "^$serial\s+device\s*$"
            if ($online) {
                $boot = & $adb -s $serial shell getprop sys.boot_completed 2>$null
                if ($boot -eq '1') { break }
            }
            if (-not $online -and $startedEmulators.ContainsKey($serial) -and $startedEmulators[$serial].HasExited) {
                throw "$serial exited during startup. See logs/$serial.err.log and logs/$serial.out.log."
            }
            Start-Sleep -Seconds 3
        } while ((Get-Date) -lt $deadline)
        if (-not $online -or $boot -ne '1') {
            throw "$serial did not finish booting."
        }

        $reportedAvd = @(Invoke-Checked $adb @('-s', $serial, 'emu', 'avd', 'name'))[0]
        if ($reportedAvd -cne $devices[$port]) {
            throw "$serial is running '$reportedAvd'. Expected '$($devices[$port])'."
        }
    }

    if (-not (Test-AppiumReady)) {
        $npmRoot = Invoke-Checked 'npm.cmd' @('root', '-g')
        $appiumDirectory = Join-Path $npmRoot 'appium'
        $manifest = Get-Content -Raw (Join-Path $appiumDirectory 'package.json') | ConvertFrom-Json
        $entry = Join-Path $appiumDirectory $manifest.bin.appium
        $appium = Start-Process -FilePath 'node.exe' -PassThru -WindowStyle Hidden `
            -ArgumentList @(('"{0}"' -f $entry), '--address', '127.0.0.1', '--port', '4723') `
            -RedirectStandardOutput 'logs/appium.out.log' -RedirectStandardError 'logs/appium.err.log'

        $deadline = (Get-Date).AddSeconds(60)
        while (-not (Test-AppiumReady)) {
            if ($appium.HasExited -or (Get-Date) -ge $deadline) {
                throw 'Appium did not start on port 4723. See logs/appium.err.log.'
            }
            Start-Sleep -Seconds 2
        }
    }

    & $RunTests
} finally {
    if ($appium -and -not $appium.HasExited) {
        Stop-Process -InputObject $appium -ErrorAction SilentlyContinue
    }
    foreach ($serial in $startedEmulators.Keys) {
        try {
            Invoke-Checked $adb @('-s', $serial, 'emu', 'kill')
        } catch {
            if (-not $startedEmulators[$serial].HasExited) {
                Stop-Process -InputObject $startedEmulators[$serial] -ErrorAction SilentlyContinue
            }
        }
    }
}
