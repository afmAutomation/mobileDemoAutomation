package runner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import io.cucumber.testng.TestNGCucumberRunner;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.DriverManager;
import utils.DriverManager.DeviceConfig;

import java.util.ArrayList;
import java.util.List;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "stepdefinitions",
        plugin = {
                "pretty",
                "html:target/cucumber.html",
                "json:target/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        }
)
public class TestRunner {
    //Set up the Cucumber runner
    private TestNGCucumberRunner cucumber;

    @BeforeClass(alwaysRun = true)
    public void setUpClass() {
        cucumber = new TestNGCucumberRunner(getClass());
    }

    //Pair every scenario with every device
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        List<Object[]> runs = new ArrayList<>();
        for (Object[] scenario : cucumber.provideScenarios()) {
            for (DeviceConfig device : DriverManager.DEVICES) {
                runs.add(new Object[]{scenario[0], scenario[1], device});
            }
        }
        return runs.toArray(Object[][]::new);
    }

    //Run one scenario on its assigned device
    @Test(groups = "cucumber", dataProvider = "scenarios")
    public void runScenario(PickleWrapper scenario, FeatureWrapper feature, DeviceConfig device) {
        DriverManager.runOnDevice(device, () -> cucumber.runScenario(scenario.getPickle()));
    }

    //Finish the Cucumber run
    @AfterClass(alwaysRun = true)
    public void tearDownClass() {
        if (cucumber != null) {
            cucumber.finish();
        }
    }
}