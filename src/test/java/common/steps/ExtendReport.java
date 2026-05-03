package common.steps;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.NoSuchElementException;

public class ExtendReport {


    public void generateReport() {
        // 1. Define the reporter (Spark replaces HtmlReporter)
        // Ensure filepath and filename are concatenated as a valid String path
        ExtentSparkReporter spark = new ExtentSparkReporter("target/SparkReport.html");

        // 2. Initialize the Report Engine
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);

        // 3. Create the Test entry
        ExtentTest test = extent.createTest("Test Name", "Test Description");

        try {
            // Replace with your actual Selenium command, e.g., loginButton.click();
            // command1;
            test.log(Status.PASS, "Step detail: Success");
        } catch (NoSuchElementException e) {
            // Log the specific failure detail with the exception message
            test.log(Status.FAIL, "Step detail: " + e.getMessage());
        }

        // 4. CRITICAL: Flush the report to disk
        // Without this call, the .html file will not be generated or will be empty.
        extent.flush();
    }
}