package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.DriverManager;
import utils.ScreenshotUtils;

public class Hooks {



    @Before
    public void setUp()
    {
        DriverManager.initDriver();
    }

    @After
    public void tearDown(Scenario scenario)
    {
        if (scenario.isFailed())
        {
            ScreenshotUtils.takeScreenShot(scenario.getName());
        }
        DriverManager.quitDriver();
    }
}
