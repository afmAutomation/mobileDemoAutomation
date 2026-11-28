package pageobjects;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utils.ConfigReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CheckoutPage extends BasePage {

    public Map<String, String> checkoutDetails = new ConcurrentHashMap<>();

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/checkoutTitleTV")
    private WebElement checkoutTitle;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/enterShippingAddressTV")
    private WebElement shippingAddressText;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/fullNameET")
    private WebElement shippingFullNameElement;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/address1ET")
    private WebElement shippingAddressLine1Element;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cityET")
    private WebElement shippingCityElement;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/zipET")
    private WebElement shippingZipcodeElement;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/countryET")
    private WebElement shippingCountryElement;
    @AndroidFindBy(accessibility = "Saves user info for checkout")
    private WebElement proceedToPayment;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/enterPaymentMethodTV")
    private WebElement enterPaymentText;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    private WebElement cardFullNameElement;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cardNumberET")
    private WebElement cardNumberElement;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/expirationDateET")
    private WebElement cardExpiryElement;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/securityCodeET")
    private WebElement cardSecurityCodeElement;
    @AndroidFindBy(accessibility = "Saves payment info and launches screen to review checkout data")
    private WebElement reviewOrderBtn;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Review your order\")")
    private WebElement reviewOrderText;


    private static final Logger logger = LogManager.getLogger(CheckoutPage.class);

    public void entersShippingAddress () {

        waitUntilElementIsVisible(checkoutTitle);
        waitUntilElementIsVisible(shippingAddressText);
        Assert.assertTrue(isElementDisplayed(shippingAddressText), "Shipping address page not displayed properly");
        logger.info("Shipping address page displayed properly");
        waitUntilElementIsClickable(shippingFullNameElement);
        sendKeysToElement(shippingFullNameElement, ConfigReader.getProperty("shippingFullName"));
        waitUntilElementIsClickable(shippingAddressLine1Element);
        sendKeysToElement(shippingAddressLine1Element, ConfigReader.getProperty("shippingAddressLine1"));
        waitUntilElementIsClickable(shippingCityElement);
        sendKeysToElement(shippingCityElement, ConfigReader.getProperty("shippingCity"));
        waitUntilElementIsClickable(shippingZipcodeElement);
        sendKeysToElement(shippingZipcodeElement, ConfigReader.getProperty("shippingZipcode"));
        waitUntilElementIsClickable(shippingCountryElement);
        sendKeysToElement(shippingCountryElement, ConfigReader.getProperty("shippingCountry"));
        waitUntilElementIsVisible(proceedToPayment);
        proceedToPayment.click();

    }

    public void enterCCPaymentDetails () {

        waitUntilElementIsVisible(enterPaymentText);
        Assert.assertTrue(isElementDisplayed(enterPaymentText), "Enter Payment details page not displayed properly");
        logger.info("Enter Payment details page displayed properly");
        sendKeysToElement(cardFullNameElement, ConfigReader.getProperty("cardFullName"));
        waitUntilElementIsClickable(cardNumberElement);
        sendKeysToElement(cardNumberElement, ConfigReader.getProperty("cardNumber"));
        waitUntilElementIsClickable(cardExpiryElement);
        sendKeysToElement(cardExpiryElement, ConfigReader.getProperty("cardExpiry"));
        waitUntilElementIsClickable(cardSecurityCodeElement);
        sendKeysToElement(cardSecurityCodeElement, ConfigReader.getProperty("cardSecurityCode"));
        waitUntilElementIsClickable(reviewOrderBtn);
        reviewOrderBtn.click();

    }

    public void reviewsAndPlacesOrder () {

        waitUntilElementIsVisible(reviewOrderText);
        Assert.assertTrue(isElementDisplayed(reviewOrderText), "Review Order page not displayed properly");
        logger.info("Review Order page displayed properly");

    }

}
