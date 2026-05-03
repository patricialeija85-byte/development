package project.pages;

import common.pages.IsLoaded;
import common.pages.Page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CareersPage extends Page<CareersPage> {


    //WebElements//

    @FindBy(xpath="//a[contains(text(),'Wolters Kluwer Careers')]")
    public WebElement woltersKluwerCareersHeader;


    /*
     * Page constructor.
     *
     * @param driver
     */
    public CareersPage(WebDriver driver) {super(driver);}

    @Override
    protected void isLoaded() throws Error{
        IsLoaded.forThis(driver)
                .whenElementIsVisible(woltersKluwerCareersHeader,"Header is displayed.");
    }


    /**
     * Navigate to login page
     */




}
