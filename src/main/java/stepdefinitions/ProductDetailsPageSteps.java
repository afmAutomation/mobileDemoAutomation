package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import utils.DriverManager;

public class ProductDetailsPageSteps extends DriverManager {

    @And("User navigates to product details page & add the item to cart having")
    public void userNavigatesToProductDetailsPageAndAddToCart (DataTable productQuantityDatatable) {
        ProductDetailsPage.get().navigateToProductDetailsPageAndAddToCart(productQuantityDatatable);
    }

}
