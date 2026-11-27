package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import utils.DriverManager;

public class LaunchAppAndLoginSteps extends DriverManager {

    @Given("^User launches the App$")
    public void userLaunchesApp () throws InterruptedException {
        LaunchAppAndLoginPage.get().launchApp();
    }

    @When("^User navigates to Login Page$")
    public void userNavigatesToLogin () {
        LaunchAppAndLoginPage.get().navigateToLogin();
    }

    @And("^User login with valid credentials$")
    public void userLoginValidCredentials () {
        LaunchAppAndLoginPage.get().loginValidCredentials();
    }

}
