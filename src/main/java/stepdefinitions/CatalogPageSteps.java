package stepdefinitions;

import io.cucumber.java.en.When;
import utils.DriverManager;

public class CatalogPageSteps extends DriverManager {

    @When("User selects {string} product from catalog")
    public void userSelectsProductFromCatalog (String productName) throws InterruptedException {
        CatalogPage.get().selectProductFromCatalog(productName);
    }

}
