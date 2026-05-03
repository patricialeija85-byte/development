package common.steps;

import common.time.Sleep;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


/**
 * Browser/Selenium driver management
 */
public class ReportSteps extends Steps {

    public ReportSteps(World world) {
        super(world);
    }

    public void takeScreenshot() {
        final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("d MMM uuuu - HH:mm:ss");
        final LocalDateTime now = LocalDateTime.now();
        final String date = dtf.format(now);
        final String comment = "Step passed " + date;
        world.report.log(comment);
        world.report.screenShot(world.driver, comment);
        Sleep.sleep(3, "Wait for screenshot");
    }

    @AfterStep("@Report")
    public void epilogue(Scenario scenario) {
        world.report.build(scenario);
    }
}


