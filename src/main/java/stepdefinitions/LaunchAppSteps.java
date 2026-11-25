package stepdefinitions;

import io.cucumber.java.en.Given;
import utils.DriverManager;

public class LaunchAppSteps extends DriverManager {

    @Given("^User launches the App$")
    public void userLaunchesApp () throws InterruptedException {
        LaunchAppPage.get().launchApp();
    }

}
