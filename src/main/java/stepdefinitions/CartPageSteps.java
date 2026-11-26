package stepdefinitions;

import io.cucumber.java.en.And;
import pageobjects.CartPage;
import utils.DriverManager;

public class CartPageSteps extends DriverManager {

    @And("User verifies cart page & proceeds to checkout")
    public void userVerifiesCartPageAndProceedsToCheckout () {
        CartPage.get().verifiesCartPageAndProceedsToCheckout();
    }

}
