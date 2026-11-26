package pageobjects;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

public class ProductDetailsPage extends BasePage {

    @AndroidFindBy(accessibility = "Tap to add product to cart")
    private WebElement addToCart;
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/priceTV\")")
    private WebElement productPagePrice;
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/productTV\")")
    private WebElement productNameTextElement;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartTV")
    private WebElement numberOfProductsCartIcon;

    private static final Logger logger = LogManager.getLogger(ProductDetailsPage.class);
}
