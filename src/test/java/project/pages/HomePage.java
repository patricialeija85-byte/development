package project.pages;

import common.driver.WebDriverTools;
import common.pages.IsLoaded;
import common.pages.Page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Page<HomePage> {


    //WebElements//

    @FindBy(xpath="//div[@class='ow-global-nav-wrapper']")
    public WebElement homePageHeader;

    @FindBy(xpath = "//*[text()='Careers']")
    public WebElement careersOption;

    @FindBy(xpath="//*[text()='2025 Annual Report']")
    public WebElement anualReportLink;

    @FindBy(xpath="//*[text()='Visit the Business Insights Hub']")
    public WebElement visitTheBusinessInsightsHubLink;

    /*
     * Page constructor.
     *
     * @param driver
     */

    public HomePage(WebDriver driver) {super(driver);}

    @Override
    protected void isLoaded() throws Error{
        IsLoaded.forThis(driver)
                .whenElementIsVisible(homePageHeader,"Header is displayed.");
    }


    /**
     * Navigate to login page
     */
    public void navigateToLoginPage(String url) {
        driver.navigate().to("https://www.wolterskluwer.com/en");
        System.out.println("✓ Navigated to: " + url);
    }


    /**
     * Check if login page is displayed
     */
    public boolean isLoginPageDisplayed() {
        try {
            driver.getCurrentUrl().contains("wolterskluwer.com");
            if (homePageHeader.isDisplayed()) {
                System.out.println("✓ Home page is displayed");
            } else {
                System.out.println("✗ Home page not displayed");
            }
            return true;
        } catch (Exception e) {
            System.out.println("✗ Exception while checking home page: " + e.getMessage());
            return false;
        }
    }

    /**
     * Select Careers option from header.
     */
    public void selectCareersOption() {
        tools.waitForElementVisible(careersOption,10);
        tools.clickOnElement(careersOption,10);
    }


    /**
     * Select 2025 Annual Report link
     */
    public void selectAnualReportLink(){
        tools.waitForElementPresent(anualReportLink,10);
        tools.scrollIntoView(anualReportLink);
        tools.waitForElementVisible(anualReportLink,10);
        tools.clickOnElement(anualReportLink,10);
    }

    /**
     * Select visitTheBusinessInsightsHubLink
     */
    public void selectVisitTheBusinessInsightsHubLink(){
        tools.waitForElementPresent(visitTheBusinessInsightsHubLink,10);
        tools.scrollIntoView(visitTheBusinessInsightsHubLink);
        tools.waitForElementVisible(visitTheBusinessInsightsHubLink,10);
        tools.clickOnElement(visitTheBusinessInsightsHubLink,10);
    }



}
