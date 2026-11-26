package pageobjects;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CatalogPage extends BasePage {

    public Map<String, String> catalogPageDetails = new ConcurrentHashMap<>();

    @AndroidFindBy(accessibility = "Displays all products of catalog")
    private WebElement allProductsCatalog;
    private WebElement productNameText;
    private WebElement selectProduct;
    private WebElement productPriceCatalogElement;

    private static final Logger logger = LogManager.getLogger(CatalogPage.class);

    public void selectProductFromCatalog (String productName) throws InterruptedException {

        waitUntilElementIsVisible(allProductsCatalog);
        Assert.assertTrue(isElementDisplayed(allProductsCatalog), "Products are not displayed in catalog");
        logger.info("Products are displayed in catalog");
        forLoopSwipeDynamic("text", productName, 0.5,0.75,0.5,0.3);
        productNameText = getDynamicElement("text", productName);
        productPriceCatalogElement = getDynamicElement("xpath", "//android.widget.TextView[@text=\"" + productName + "\"]/following-sibling::android.widget.TextView[1]");
        BigDecimal productPriceCatalog = new BigDecimal(productPriceCatalogElement.getText().replaceAll("[^0-9.]", ""));
        catalogPageDetails.put("productPrice",String.valueOf(productPriceCatalog));
        catalogPageDetails.put("productName",productName);
        selectProduct = getDynamicElement("xpath", "//android.widget.TextView[@text=\"" + productName + "\"]/preceding-sibling::android.widget.ImageView[1]");
        selectProduct.click();

    }
}
