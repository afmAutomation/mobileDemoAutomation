package stepdefinitions;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.DriverManager;

public class Hooks extends DriverManager {

    @Before
    public void setUp(Scenario scenario) throws Exception {
        String udid = getAssignedDevice().udid();
        scenario.log("Device: " + udid);

        ExtentTest extentScenario = ExtentCucumberAdapter.getCurrentScenario();
        if (extentScenario != null) {
            extentScenario.assignDevice(udid);
        }

        initializeDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {

                // Capture screenshot
                byte[] screenshot = ((TakesScreenshot) getDriver())
                        .getScreenshotAs(OutputType.BYTES);

                // Attach to Cucumber (automatically shows in Extent report)
                scenario.attach(screenshot, "image/png", "Failure Screenshot");
            }

        } catch (Exception e) {
            System.err.println("Screenshot capture failed: " + e.getMessage());
        } finally {
            quitDriver();
        }
    }
}