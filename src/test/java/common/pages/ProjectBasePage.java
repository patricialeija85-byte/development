package common.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * ProjectBasePage acts as a template for all common.pages within the project.
 * It handles common elements like login prompts and environment-specific data.
 */
public class ProjectBasePage extends Page<ProjectBasePage> {

    protected String url;
    protected String sUsername;
    protected String sPassword;

    // Common selectors for the project's authentication layer
    @FindBy(id = "idpbridge")
    private WebElement networkLoginButton;

    @FindBy(css = "#username")
    private WebElement usernameField;

    @FindBy(css = "#password")
    private WebElement passwordField;

    @FindBy(css = "input[type='submit']")
    private WebElement submitButton;

    public ProjectBasePage(WebDriver driver) {
        super(driver);
        // Load credentials from environment variables (useful for Jenkins/CI/CD)
        this.sUsername = System.getenv("AUTO_USERNAME");
        this.sPassword = System.getenv("AUTO_PASSWORD");
    }

    @Override
    protected void load() {
        // Implementation for SlowLoadableComponent
    }

    /**
     * Handles the specific login logic shared across the project.
     */
    public void handleAuthentication() {
        driver.get(url);

        // Example: Handling a specific corporate login title
        if (driver.getTitle().equals("Project Login")) {
            if (tools.isElementVisible(networkLoginButton)) {
                networkLoginButton.click();
            }

            tools.waitForElementEnabled(usernameField, 10);
            usernameField.sendKeys(sUsername);
            passwordField.sendKeys(sPassword);
            submitButton.click();
        }
    }

    @Override
    protected void isLoaded() throws Error {
        String currentUrl = driver.getCurrentUrl();

        // Check if the URL contains the expected domain
        // Using 'test_proyect' based on your privacy requirements
        if (!currentUrl.contains("test_proyect.com")) {
            throw new AssertionError("The page has not loaded correctly. Current URL: " + currentUrl);
        }

        // Additionally, verify that a critical element is visible
        // This ensures the DOM is ready for interaction
        try {
            if (!usernameField.isDisplayed()) {
                throw new AssertionError("Login page elements are not visible yet.");
            }
        } catch (Exception e) {
            throw new AssertionError("Critical UI elements were not found on the page.");
        }
    }
}
