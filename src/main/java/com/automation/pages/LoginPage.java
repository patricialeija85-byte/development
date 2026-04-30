package com.automation.pages;

import com.automation.utils.WebDriverTools;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    private WebDriver driver;
    private WebDriverTools tools;

    // Page locators - UPDATE THESE WITH ACTUAL LOCATORS
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.id("loginBtn");
    private By welcomeMessage = By.xpath("//h1[contains(text(), 'Welcome')]");
    private By errorMessage = By.xpath("//div[@class='error-message']");
    private By pageTitle = By.xpath("//h1[contains(text(), 'Login')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.tools = new WebDriverTools(driver);
    }

    /**
     * Navigate to login page
     */
    public void navigateToLoginPage(String url) {
        driver.navigate().to(url);
        System.out.println("✓ Navigated to: " + url);
    }

    /**
     * Check if login page is displayed
     */
    public boolean isLoginPageDisplayed() {
        return tools.isElementVisible(pageTitle);
    }

    /**
     * Enter username
     */
    public void enterUsername(String username) {
        WebElement element = tools.waitForElementPresent(usernameField, 10);
        tools.enterDataToInput(element, username, 5);
        System.out.println("✓ Entered username: " + username);
    }

    /**
     * Enter password
     */
    public void enterPassword(String password) {
        WebElement element = tools.waitForElementPresent(passwordField, 10);
        tools.enterDataToInput(element, password, 5);
        System.out.println("✓ Entered password");
    }

    /**
     * Click login button
     */
    public void clickLoginButton() {
        tools.clickableClick(loginButton);
        System.out.println("✓ Clicked login button");
    }

    /**
     * Perform login with credentials
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        System.out.println("✓ Login completed");
    }

    /**
     * Check if welcome message is displayed
     */
    public boolean isWelcomeMessageDisplayed() {
        return tools.isElementVisible(welcomeMessage);
    }

    /**
     * Get welcome message text
     */
    public String getWelcomeMessage() {
        return driver.findElement(welcomeMessage).getText();
    }

    /**
     * Check if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        return tools.isElementVisible(errorMessage);
    }

    /**
     * Get error message text
     */
    public String getErrorMessage() {
        WebElement element = driver.findElement(errorMessage);
        return element.getText();
    }
}
