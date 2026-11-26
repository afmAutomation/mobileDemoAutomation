package pageobjects;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CartPage extends BasePage {

    public Map<String, String> cartDetails = new ConcurrentHashMap<>();

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement myCartText;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/titleTV")
    private WebElement productNameText;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/priceTV")
    private WebElement productPriceElement;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noTV")
    private WebElement productQuantityElement;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/totalPriceTV")
    private WebElement totalCartPriceElement;
    @AndroidFindBy(accessibility = "Confirms products for checkout")
    private WebElement proceedToCheckout;

    private static final Logger logger = LogManager.getLogger(CartPage.class);

    public void verifiesCartPageAndProceedsToCheckout () {

        waitUntilElementIsVisible(myCartText);
        Assert.assertTrue(isElementDisplayed(myCartText), "Cart page not loaded properly");
        logger.info("Cart page displayed properly");
        int expectedProductQuantity = Integer.parseInt(ProductDetailsPage.get().productDetails.get("productQuantity"));
        String expectedProductName = ProductDetailsPage.get().productDetails.get("productName");
        BigDecimal expectedProductPrice = new BigDecimal(ProductDetailsPage.get().productDetails.get("productPrice"));
        String actualProductName = productNameText.getText();
        BigDecimal actualProductPrice = new BigDecimal(productPriceElement.getText().replaceAll("[^0-9.]", ""));
        int actualProductQuantity = Integer.parseInt(productQuantityElement.getText());
        Assert.assertEquals(actualProductName, expectedProductName, "Mismatch in Product Name. Expected: " + expectedProductName + ", Actual: " + actualProductName);
        Assert.assertEquals(actualProductPrice, expectedProductPrice, "Mismatch in Product Price. Expected: " + expectedProductPrice + ", Actual: " + actualProductPrice);
        Assert.assertEquals(actualProductQuantity, expectedProductQuantity, "Mismatch in Product Quantity. Expected: " + expectedProductQuantity + ", Actual: " + actualProductQuantity);
        BigDecimal expectedTotalCartPrice = actualProductPrice.multiply(BigDecimal.valueOf(actualProductQuantity));
        BigDecimal actualTotalCartPrice = new BigDecimal(totalCartPriceElement.getText().replaceAll("[^0-9.]", ""));
        Assert.assertEquals(actualTotalCartPrice, expectedTotalCartPrice, "Mismatch in Total cart price. Expected: " + expectedTotalCartPrice + ", Actual: " + actualTotalCartPrice);
        cartDetails.put("productPrice",String.valueOf(actualProductPrice));
        cartDetails.put("productName",actualProductName);
        cartDetails.put("productQuantity",String.valueOf(actualProductQuantity));
        cartDetails.put("totalCartPrice",String.valueOf(actualTotalCartPrice));
        waitUntilElementIsClickable(proceedToCheckout);
        proceedToCheckout.click();


    }


}
