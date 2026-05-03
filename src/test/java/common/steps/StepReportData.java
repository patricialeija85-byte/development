package common.steps;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.cucumber.java.Scenario;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Collect screenshots and logging data throughout a Step for addition to report upon completion.
 */
public class StepReportData {
    private ExtentSparkReporter spark;
    private ExtentReports extent;

    public void initialize() {
        spark = new ExtentSparkReporter("./target/reports/html/ExtentReportResults.html");
        extent = new ExtentReports();
        //spark.config().setTheme(Theme.DARK);
        // Create extent report instance with spark TestReport
        extent.attachReporter(spark);
    }

    public void write() {
        extent.flush();
    }

    class ReportItem {
        String text;
        byte[] screenshot;
    }

    public List<ReportItem> items = new ArrayList<>();

    /**
     * Take screenshot of full page with embedded text.
     *
     * @param driver
     * @param text
     * @return StepReportData
     */
    public StepReportData screenShot(WebDriver driver, String text) {
        return screenShot(driver, null, text);
    }

    /**
     * Take screenshot of full page with embedded timestamp.
     *
     * @param driver
     * @return StepReportData
     */
    public StepReportData screenShot(WebDriver driver) {
        return screenShot(driver, Instant.now().toString());
    }

    /**
     * Take screenshot of a specified element.
     *
     * @param driver
     * @param element
     * @return StepReportData
     */
    public StepReportData screenShot(WebDriver driver, WebElement element) {
        return screenShot(driver, element, StringUtils.EMPTY);
    }

    /**
     * General method to add screenshot fullscreen/element/comment to report.
     *
     * @param driver
     * @param element
     * @param text
     * @return
     */
    public StepReportData screenShot(WebDriver driver, WebElement element, String text) {
        byte[] screenshot;
        try {
            //Sleep.sleep(1, "screenshot");

            if (element == null) {
                screenshot = takeScreenShotAsByte(driver, null);
            } else {
                screenshot = takeScreenShotAsByte(driver, element);
            }

            ReportItem item = new ReportItem();
            item.screenshot = screenshot;
            item.text = text;

            items.add(item);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    /**
     * Return screenshot byte array.
     *
     * @param driver
     * @param element
     * @return
     * @throws IOException
     */

    private static byte[] takeScreenShotAsByte(WebDriver driver, WebElement element) throws IOException {
        Screenshot fpScreenshot;

        AShot ashot = new AShot()
                .shootingStrategy(ShootingStrategies.viewportPasting(100));

        // Hide scroll bars.
        ((JavascriptExecutor) driver).executeScript("document.body.style.overflow = 'hidden';");

        if (element == null) {
            fpScreenshot = ashot.takeScreenshot(driver);
        } else {
            fpScreenshot = ashot.takeScreenshot(driver, element);
        }

        // Reset scroll bars.
        ((JavascriptExecutor) driver).executeScript("document.body.style.overflow = 'auto';");

        BufferedImage originalImage = fpScreenshot.getImage();

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            ImageIO.write(originalImage, "png", baos);
            baos.flush();
            return baos.toByteArray();
        }
    }

    /**
     * General method to add basic screenshot to report.
     *
     * @param driver
     * @param text
     * @return
     */
    public StepReportData basicScreenShot(WebDriver driver, String text) {

        byte[] screenshot;
        try {
            //Sleep.sleep(1, "screenshot");

            screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            ReportItem item = new ReportItem();
            item.screenshot = screenshot;
            item.text = text;

            items.add(item);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    /**
     * Add a log item for extent report with prepended status (tick/cross) icon.
     *
     * @param pass
     * @param text
     * @return StepReportData
     */
    public StepReportData log(Boolean pass, String text) {
        return log(getExtentReportResultIcon(pass) + text);
    }

    /**
     * Add a log item for addition to report.
     *
     * @param text
     * @return StepReportData
     */
    public StepReportData log(String text) {

        ReportItem item = new ReportItem();
        item.text = text;
        items.add(item);
        return this;
    }

    /**
     * Take accumulated items and add them to the scenario.
     * <p>
     * Text is embedded into the image.
     *
     * @param scenario
     */
    public void build(Scenario scenario) {

        for (ReportItem item : items) {

            if (item.screenshot == null) {
                if (!item.text.equals(StringUtils.EMPTY)) {
                    scenario.log("<samp>" + item.text + "</samp><br>");
                }
            } else {

                if (!item.text.equals(StringUtils.EMPTY)) {
                    try {
                        int x = 100, y = 100;
                        ByteArrayInputStream bis = new ByteArrayInputStream(item.screenshot);
                        BufferedImage image = ImageIO.read(bis);

                        Graphics g = image.getGraphics();

                        g.setFont(g.getFont().deriveFont(12f));

                        drawString(g, item.text, x, y);
                        g.dispose();

                        ByteArrayOutputStream bos = new ByteArrayOutputStream();
                        ImageIO.write(image, "png", bos);
                        item.screenshot = bos.toByteArray();

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                scenario.attach(item.screenshot, "image/png", "Screenshot");
            }
        }
        items.clear();
    }

    void drawString(Graphics g, String text, int x, int y) {

        String line = text;

        //for (String line : text.split("\n")) {
        Rectangle2D rect = g.getFontMetrics().getStringBounds(line.trim(), g);

        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(x,
                y - g.getFontMetrics().getAscent(),
                (int) rect.getWidth(),
                (int) rect.getHeight());

        g.setColor(Color.BLACK);
        g.drawString(line.trim(), x, y);

        y += g.getFontMetrics().getHeight();
    }

    private String getExtentReportResultIcon(Boolean pass) {

        String result;

        if (pass) {
            result = "<span class=\"status pass\" title=\"pass\"><i class=\"material-icons\">check_circle</i></span>";
        } else {
            result = "<span class=\"status fail\" title=\"fail\"><i class=\"material-icons\">cancel</i></span>" + " *FAIL* ";
        }
        return result;
    }
}