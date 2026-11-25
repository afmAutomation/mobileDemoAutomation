package pageobjects;


import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class LaunchAppPage extends BasePage {

    @AndroidFindBy(accessibility = "App logo and name")
    private WebElement appLogoName;
    @AndroidFindBy(accessibility = "Displays all products of catalog")
    private WebElement allProductsCatalog;

    private static final Logger logger = LogManager.getLogger(LaunchAppPage.class);

    public void launchApp () throws InterruptedException {

        Thread.sleep(10000);

        waitUntilElementIsVisible(appLogoName);
        Assert.assertTrue(isElementDisplayed(appLogoName), "App launch failed");
        logger.info("App install & launch successful");
        waitUntilElementIsVisible(allProductsCatalog);

    }

}
