package stepdefinitions;

import io.cucumber.java.en.And;
import utils.DriverManager;

public class CheckoutPageSteps extends DriverManager {

    @And("User enters shipping address & proceeds to payment")
    public void userEntersShippingAddressAndProceedsToPayment () {
        CheckoutPage.get().entersShippingAddress();
    }

    @And("User enters CC payment details")
    public void userEntersCCPaymentDetails () {
        CheckoutPage.get().enterCCPaymentDetails();
    }

    @And("User reviews & places the order")
    public void userReviewsAndPlacesOrder () {
        CheckoutPage.get().reviewsAndPlacesOrder();
    }

}
