package utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pageobjects.*;

import java.net.MalformedURLException;
import java.net.URL;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.nio.file.Paths;
import java.time.Duration;
import java.util.List;

public class DriverManager {

    public record DeviceConfig(String udid, int systemPort) {}

    public static final List<DeviceConfig> DEVICES = List.of(
            new DeviceConfig("emulator-5556", 8300)
//            new DeviceConfig("emulator-5554", 8301)
    );

    private static final ThreadLocal<DeviceConfig> assignedDevice = new ThreadLocal<>();

    protected static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    protected static ThreadLocal<LaunchAppAndLoginPage> LaunchAppAndLoginPage = new ThreadLocal<>();
    protected static ThreadLocal<CatalogPage> CatalogPage = new ThreadLocal<>();
    protected static ThreadLocal<ProductDetailsPage> ProductDetailsPage = new ThreadLocal<>();
    protected static ThreadLocal<CartPage> CartPage = new ThreadLocal<>();
    protected static ThreadLocal<CheckoutPage> CheckoutPage = new ThreadLocal<>();

    private static final Logger logger = LogManager.getLogger(DriverManager.class);

    public static void runOnDevice(DeviceConfig device, Runnable scenario) {
        synchronized (device) {
            assignedDevice.set(device);
            try {
                scenario.run();
            } finally {
                assignedDevice.remove();
            }
        }
    }

    protected static DeviceConfig getAssignedDevice() {
        return assignedDevice.get();
    }

    public static void initializeDriver() throws MalformedURLException {
        URL url = new URL("http://127.0.0.1:4723/");
        DeviceConfig device = getAssignedDevice();

        try {
            logger.info("Starting Appium session on {} with systemPort {}",
                    device.udid(), device.systemPort());

            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName("Android");
            options.setUdid(device.udid());
            options.setSystemPort(device.systemPort());

            String appPath = Paths.get("src", "apps", "mda-2.2.0-25.apk")
                    .toAbsolutePath().toString();
            options.setApp(appPath);
            options.setAppPackage("com.saucelabs.mydemoapp.android");
            options.setAppActivity(
                    "com.saucelabs.mydemoapp.android.view.activities.SplashActivity");

            options.setAutoGrantPermissions(true);
            options.setCapability("appium:enforceXPath1", true);
            options.setIgnoreHiddenApiPolicyError(true);
            options.setNewCommandTimeout(Duration.ofSeconds(300));
            options.setUiautomator2ServerLaunchTimeout(Duration.ofSeconds(60));
            options.setUiautomator2ServerInstallTimeout(Duration.ofSeconds(60));

            driver.set(new AndroidDriver(url, options));

            LaunchAppAndLoginPage.set(new LaunchAppAndLoginPage());
            CatalogPage.set(new CatalogPage());
            ProductDetailsPage.set(new ProductDetailsPage());
            CartPage.set(new CartPage());
            CheckoutPage.set(new CheckoutPage());
        } catch (RuntimeException startupFailure) {
            try {
                quitDriver();
            } catch (RuntimeException cleanupFailure) {
                startupFailure.addSuppressed(cleanupFailure);
            }
            throw startupFailure;
        }
    }

    public static AppiumDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        AppiumDriver activeDriver = driver.get();

        try {
            if (activeDriver != null) {
                try {
                    logger.info("Uninstalling App");
                    ((AndroidDriver) activeDriver)
                            .removeApp("com.saucelabs.mydemoapp.android");
                    logger.info("App uninstall successful");
                } finally {
                    activeDriver.quit();
                }
            }
        } finally {
            driver.remove();
            LaunchAppAndLoginPage.remove();
            CatalogPage.remove();
            ProductDetailsPage.remove();
            CartPage.remove();
            CheckoutPage.remove();
        }
    }
}

