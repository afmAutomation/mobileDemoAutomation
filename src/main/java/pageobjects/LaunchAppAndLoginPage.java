package pageobjects;


import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class LaunchAppAndLoginPage extends BasePage {

    @AndroidFindBy(accessibility = "App logo and name")
    private WebElement appLogoName;
    @AndroidFindBy(accessibility = "View menu")
    private WebElement hamburgerMenuIcon;
    @AndroidFindBy(accessibility = "Login Menu Item")
    private WebElement loginOption;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/loginTV")
    private WebElement loginText;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/username1TV")
    private WebElement validCredentials;
    @AndroidFindBy(accessibility = "Tap to login with given credentials")
    private WebElement loginBtn;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/enterShippingAddressTV")
    private WebElement shippingAddressText;

    private static final Logger logger = LogManager.getLogger(LaunchAppAndLoginPage.class);

    public void launchApp () throws InterruptedException {

        Thread.sleep(10000);

        waitUntilElementIsVisible(appLogoName);
        Assert.assertTrue(isElementDisplayed(appLogoName), "App launch failed");
        logger.info("App install & launch successful");

    }

    public void navigateToLogin () {

        waitUntilElementIsVisible(hamburgerMenuIcon);
        hamburgerMenuIcon.click();
        waitUntilElementIsVisible(loginOption);
        Assert.assertTrue(isElementDisplayed(loginOption), "Menu options are not displayed");
        logger.info("Menu options are displayed");
        loginOption.click();

    }

    public void loginValidCredentials () {

        if (isElementDisplayed(shippingAddressText)) {
            logger.info("Shipping address page is displayed as the user is already logged in");
            return;
        }
        waitUntilElementIsVisible(loginText);
        Assert.assertTrue(isElementDisplayed(loginText), "Login page not displayed");
        logger.info("Login page displayed properly");
        waitUntilElementIsVisible(validCredentials);
        validCredentials.click();
        waitUntilElementIsVisible(loginBtn);
        loginBtn.click();

    }

}
