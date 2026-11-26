package pageobjects;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.cucumber.datatable.DataTable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ProductDetailsPage extends BasePage {

    public Map<String, String> productDetails = new ConcurrentHashMap<>();

    @AndroidFindBy(accessibility = "Tap to add product to cart")
    private WebElement addToCart;
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/priceTV\")")
    private WebElement productPagePrice;
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/productTV\")")
    private WebElement productNameTextElement;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartTV")
    private WebElement numberOfProductsCartIcon;
    @AndroidFindBy(accessibility = "Increase item quantity")
    private WebElement increaseQuantity;

    private static final Logger logger = LogManager.getLogger(ProductDetailsPage.class);

    public void navigateToProductDetailsPageAndAddToCart (DataTable productQuantityDatatable) throws InterruptedException {

        List<Map<String, String>> productQuantityData = productQuantityDatatable.asMaps(String.class, String.class);
        int productQuantity = Integer.parseInt(productQuantityData.getFirst().get("quantity"));
        String expectedProductName = CatalogPage.get().catalogPageDetails.get("productName");
        BigDecimal expectedProductPrice = new BigDecimal(CatalogPage.get().catalogPageDetails.get("productPrice"));
        waitUntilElementIsVisible(productNameTextElement);
        String actualProductName = productNameTextElement.getText();
        Assert.assertEquals(actualProductName, expectedProductName, "Mismatch in selected product. Expected: " + expectedProductName + " Actual: " + actualProductName);
        logger.info("Selected Product details are displayed");
        BigDecimal actualProductPrice = new BigDecimal(productPagePrice.getText().replaceAll("[^0-9.]", ""));
        Assert.assertEquals(actualProductPrice, expectedProductPrice, "Mismatch in Product Price. Expected: " + expectedProductPrice + ", Actual: " + actualProductPrice);
        if (productQuantity > 1) {
            for (int i=1; i<productQuantity; i++) {
                increaseQuantity.click();
            }
        }
        addToCart.click();
        waitUntilElementIsVisible(numberOfProductsCartIcon);
        Assert.assertEquals(numberOfProductsCartIcon.getText(), String.valueOf(productQuantity), "Mismatch in Product Quantity. Expected: " + String.valueOf(productQuantity) + ", Actual: " + numberOfProductsCartIcon.getText());
        productDetails.put("productPrice",String.valueOf(actualProductPrice));
        productDetails.put("productName",actualProductName);
        productDetails.put("productQuantity",String.valueOf(productQuantity));
        waitUntilElementIsClickable(numberOfProductsCartIcon);
        numberOfProductsCartIcon.click();

    }
}
