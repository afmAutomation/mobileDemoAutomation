package pageobjects;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utils.ConfigReader;

import java.math.BigDecimal;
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
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/titleTV")
    private WebElement productNameText;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/priceTV")
    private WebElement productPriceCheckout;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/fullNameTV")
    private WebElement shippingAddressFullNameText;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cardNumberTV")
    private WebElement cardNumberText;
    @AndroidFindBy(accessibility = "LinkedIn")
    private WebElement linkedinIcon;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/amountTV")
    private WebElement deliveryFeeElement;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/itemNumberTV")
    private WebElement productQuantityText;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/totalAmountTV")
    private WebElement totalAmountText;
    @AndroidFindBy(accessibility = "Completes the process of checkout")
    private WebElement placeOrderBtn;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/thankYouTV")
    private WebElement thankYouMessage;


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
        String actualProductName = productNameText.getText();
        String expectedProductName = CartPage.get().cartDetails.get("productName");
        Assert.assertEquals(actualProductName, expectedProductName, "Mismatch in product name. Expected: " + expectedProductName + ", Actual: " + actualProductName);
        waitUntilElementIsVisible(productPriceCheckout);
        BigDecimal actualProductPrice = new BigDecimal(productPriceCheckout.getText().replaceAll("[^0-9.]", ""));
        BigDecimal expectedProductPrice = new BigDecimal(CartPage.get().cartDetails.get("productPrice"));
        Assert.assertEquals(actualProductPrice, expectedProductPrice, "Mismatch in product price. Expected: " + expectedProductPrice + ", Actual: " + actualProductPrice);
        waitUntilElementIsVisible(shippingAddressFullNameText);
        String actualShippingAddressFullName = shippingAddressFullNameText.getText();
        String expectedShippingAddressFullName = ConfigReader.getProperty("shippingFullName");
        Assert.assertEquals(actualShippingAddressFullName, expectedShippingAddressFullName, "Mismatch in Shipping address full name. Expected: " + expectedShippingAddressFullName + ", Actual: " + actualShippingAddressFullName);
        forLoopSwipe(linkedinIcon, 0.5,0.75,0.5,0.3);
        waitUntilElementIsVisible(cardNumberText);
        String actualCardNumber = cardNumberText.getText();
        String expectedCardNumber = ConfigReader.getProperty("cardNumber");
        Assert.assertEquals(actualCardNumber, expectedCardNumber, "Mismatch in card number. Expected: " + expectedCardNumber + ", Actual: " + actualCardNumber);
        waitUntilElementIsVisible(productQuantityText);
        String actualProductQuantity = productQuantityText.getText();
        String expectedProductQuantity = CartPage.get().cartDetails.get("productQuantity") + " Items";
        Assert.assertEquals(actualProductQuantity, expectedProductQuantity, "Mismatch in product quantity. Expected: " + expectedProductQuantity + ", Actual: " + actualProductQuantity);
        waitUntilElementIsVisible(deliveryFeeElement);
        BigDecimal actualTotalPrice = new BigDecimal(totalAmountText.getText().replaceAll("[^0-9.]", ""));
        BigDecimal deliveryFee = new BigDecimal(deliveryFeeElement.getText().replaceAll("[^0-9.]", ""));
        BigDecimal expectedTotalPrice = new BigDecimal(CartPage.get().cartDetails.get("totalCartPrice")).add(deliveryFee);
        Assert.assertEquals(actualTotalPrice, expectedTotalPrice, "Mismatch in Total Price. Expected: " + expectedTotalPrice + ", Actual: " + actualTotalPrice);
        waitUntilElementIsVisible(placeOrderBtn);
        placeOrderBtn.click();

    }

    public void orderPlaced () {

        waitUntilElementIsVisible(thankYouMessage);
        Assert.assertTrue(isElementDisplayed(thankYouMessage), "Order placed confirmation page & message not displayed properly");
        logger.info("Order placed confirmation page & message displayed properly");

    }

}
