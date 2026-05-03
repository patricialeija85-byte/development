package common.hooks;

import common.steps.Steps;
import common.steps.World;
import common.driver.WebDriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.logging.Log;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;


public class CucumberHooks extends Steps {

    // Class properties
    private static boolean webDriverManager = false;

    // Class constructor
    public CucumberHooks(World world) {
        super(world);
    }

    /**
     * Before hooks run before the first step of each scenario
     */
    @Before(value = "@setupBrowser")
    public void prologue() {
        if (!webDriverManager) {
            WebDriverManager.chromedriver().setup();
            webDriverManager = true;
        }

        world.driver = new WebDriverFactory(world.context).getDriver();

        // Maximize the window to avoid issues on Docker containers
        // world.driver.manage().window().setSize(new Dimension(1600, 1200));
        String profile = System.getProperty("profile");

        if (!profile.contains("local.properties")) {
            world.driver.manage().window().maximize(); // Docker Setting
        }

        if (profile.contains("local.properties")) { // Move the window to the top left of the primary monitor
            world.driver.manage().window().setPosition(new Point(0, 0)); // Local Setting
        }

        Dimension windowResolution = world.driver.manage().window().getSize();
        Log.trace(String.format("Current browser resolution is: %s", windowResolution));
    }

    /** Step hooks invoked before and after a step */
//  @BeforeStep
//  public void beforeStepHook(Scenario scenario){
//      // Do something before each step
//  }

    /** Step hooks invoked before and after a step */
//  @AfterStep
//  public void afterStepHook(Scenario scenario){
//      // Do something after each step
//  }

    /**
     * Embed screenshot in a report upon scenario failure
     */
    @After(order = 1, value = "@setupBrowser")
    public void screenshots(Scenario scenario) {
        if (scenario.isFailed()) {
            // 'native' cucumber reporting
            Log.debug(String.format("The scenario: '%s' failed!", scenario.getName()));
            try {
                final byte[] screenshot = ((TakesScreenshot) world.driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            } catch (Exception e) {
                Log.debug(String.format("Could not attach screenshot to the scenario due to: %s", e));
            }
        }
    }

    /**
     * After hooks run after the last step of each scenario, even when the step result is failed, undefined, pending, or skipped
     */
    @After(order = 0, value = "@setupBrowser")
    public void epilogue() {
        if (world.driver != null) {
            world.driver.quit();
            world.driver = null;
        }
    }
}
