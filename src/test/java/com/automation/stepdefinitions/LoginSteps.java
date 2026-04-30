package com.automation.stepdefinitions;

import com.automation.driver.DriverManager;
import com.automation.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.assertj.core.api.Assertions;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;

    // Test data - UPDATE THESE WITH YOUR ACTUAL VALUES
    private static final String LOGIN_URL = "http://localhost:8080/login"; // Update with your app URL
    private static final String VALID_USERNAME = "testuser";
    private static final String VALID_PASSWORD = "password123";
    private static final String INVALID_USERNAME = "invaliduser";
    private static final String INVALID_PASSWORD = "wrongpassword";

    public LoginSteps() {
        this.driver = DriverManager.getDriver();
        this.loginPage = new LoginPage(driver);
    }

    // ============== GIVEN STEPS ==============

    @Given("I am on the login page")
    public void i_am_on_login_page() {
        loginPage.navigateToLoginPage(LOGIN_URL);
        boolean isDisplayed = loginPage.isLoginPageDisplayed();
        Assertions.assertThat(isDisplayed).as("Login page is not displayed").isTrue();
        System.out.println("✓ Login page is displayed");
    }

    // ============== WHEN STEPS ==============

    @When("I enter valid credentials")
    public void i_enter_valid_credentials() {
        loginPage.enterUsername(VALID_USERNAME);
        loginPage.enterPassword(VALID_PASSWORD);
        System.out.println("✓ Valid credentials entered");
    }

    @When("I enter invalid credentials")
    public void i_enter_invalid_credentials() {
        loginPage.enterUsername(INVALID_USERNAME);
        loginPage.enterPassword(INVALID_PASSWORD);
        System.out.println("✓ Invalid credentials entered");
    }

    @When("I enter username {string}")
    public void i_enter_username(String username) {
        loginPage.enterUsername(username);
        System.out.println("✓ Username entered: " + username);
    }

    @When("I enter password {string}")
    public void i_enter_password(String password) {
        loginPage.enterPassword(password);
        System.out.println("✓ Password entered");
    }

    // ============== AND STEPS ==============

    @And("I click the login button")
    public void i_click_login_button() {
        loginPage.clickLoginButton();
        System.out.println("✓ Login button clicked");
    }

    // ============== THEN STEPS ==============

    @Then("I should be redirected to the homepage")
    public void i_should_be_redirected_to_homepage() {
        boolean isWelcomeDisplayed = loginPage.isWelcomeMessageDisplayed();
        Assertions.assertThat(isWelcomeDisplayed).as("User not redirected to homepage").isTrue();
        System.out.println("✓ User redirected to homepage");
    }

    @Then("I should see a welcome message")
    public void i_should_see_welcome_message() {
        boolean isDisplayed = loginPage.isWelcomeMessageDisplayed();
        Assertions.assertThat(isDisplayed).as("Welcome message not displayed").isTrue();
        String message = loginPage.getWelcomeMessage();
        System.out.println("✓ Welcome message displayed: " + message);
    }

    @Then("I should see an error message")
    public void i_should_see_error_message() {
        boolean isDisplayed = loginPage.isErrorMessageDisplayed();
        Assertions.assertThat(isDisplayed).as("Error message not displayed").isTrue();
        String errorMsg = loginPage.getErrorMessage();
        System.out.println("✓ Error message displayed: " + errorMsg);
    }
}
