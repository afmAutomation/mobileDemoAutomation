package stepdefinitions;

import io.cucumber.java.en.When;
import utils.DriverManager;

public class ProductPageSteps extends DriverManager{

    @When("User selects {string} product from catalog")
    public void userSelectsProductFromCatalog (String productName) throws InterruptedException {
        LaunchAppPage.get().launchApp();
    }

}
