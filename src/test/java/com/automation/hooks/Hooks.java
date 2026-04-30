package com.automation.hooks;

import com.automation.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {

    private WebDriver driver;

    @Before
    public void setUp() {
        System.out.println("\n==================== TEST STARTED ====================");
        DriverManager.initializeDriver(System.getProperty("browser", "chrome"));
        driver = DriverManager.getDriver();
        System.out.println("✓ WebDriver initialized");
    }

    @After
    public void tearDown() {
        System.out.println("✓ Test cleanup in progress...");
        DriverManager.quitDriver();
        System.out.println("✓ WebDriver closed");
        System.out.println("==================== TEST COMPLETED ====================\n");
    }
}
