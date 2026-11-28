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

public class DriverManager {

    protected static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    protected static ThreadLocal<LaunchAppAndLoginPage> LaunchAppAndLoginPage = new ThreadLocal<>();
    protected static ThreadLocal<CatalogPage> CatalogPage = new ThreadLocal<>();
    protected static ThreadLocal<ProductDetailsPage> ProductDetailsPage = new ThreadLocal<>();
    protected static ThreadLocal<CartPage> CartPage = new ThreadLocal<>();
    protected static ThreadLocal<CheckoutPage> CheckoutPage = new ThreadLocal<>();

    private static final Logger logger = LogManager.getLogger(DriverManager.class);

    public static void initializeDriver() throws MalformedURLException {
        logger.info("Installing App");

        UiAutomator2Options options = new UiAutomator2Options();

// Device & App Identification
        options.setPlatformName("Android");
        options.setPlatformVersion("15");
        options.setDeviceName("sdk_gphone16k_x86_64");
        options.setUdid("emulator-5554");
        String appPath = Paths.get("src", "apps", "mda-2.2.0-25.apk").toAbsolutePath().toString();
        options.setApp(appPath);
        options.setAppPackage("com.saucelabs.mydemoapp.android");
        options.setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity");

// Permissions & Execution Flags
        options.setAutoGrantPermissions(true);
        options.setCapability("appium:enforceXPath1", true);
        options.setIgnoreHiddenApiPolicyError(true);

// Stability Settings (Fixes Socket Hang Up & ADB Offline)
        options.setSystemPort(8300); // Uses a dedicated port to avoid collisions
        options.setNewCommandTimeout(Duration.ofSeconds(300));
        options.setUiautomator2ServerLaunchTimeout(Duration.ofSeconds(60));
        options.setUiautomator2ServerInstallTimeout(Duration.ofSeconds(60));

// Initialize Driver
        URL url = new URL("http://127.0.0.1:4723/"); // Appium 2.x default endpoint
        driver.set(new AndroidDriver(url, options));

        LaunchAppAndLoginPage.set(new LaunchAppAndLoginPage());
        CatalogPage.set(new CatalogPage());
        ProductDetailsPage.set(new ProductDetailsPage());
        CartPage.set(new CartPage());
        CheckoutPage.set(new CheckoutPage());

    }

    public static AppiumDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            logger.info("Uninstalling App");
            ((AndroidDriver) driver.get()).removeApp("com.saucelabs.mydemoapp.android");
            logger.info("App uninstall successful");
            driver.get().quit();
            driver.remove();
        }
        LaunchAppAndLoginPage.remove();
        CatalogPage.remove();
        ProductDetailsPage.remove();
        CartPage.remove();
        CheckoutPage.remove();

    }
}

