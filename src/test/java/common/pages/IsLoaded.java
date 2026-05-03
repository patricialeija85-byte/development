package common.pages;
import org.openqa.selenium.*;
import java.util.ArrayList;
import java.util.List;

/*
Check if elements are present on webpage within page object.

Usage:

IsLoaded.forThis(searchContext).
whenElementIsVisible(SEND_BUTTON, "Send Button").
whenElementIsEnabled(SEND_BUTTON, "Send Button").
whenElementIsVisible(NAME_FIELD, "Name Input").
whenElementIsEnabled(NAME_FIELD, "Name Input");

*/
public class IsLoaded {

    private final SearchContext searchContext;
    private final WebDriver driver;

    private IsLoaded(WebDriver driver, SearchContext element) {
        this.driver = driver;

        if (element != null) {
            this.searchContext = element;
        } else {
            this.searchContext = driver;
        }
    }

    public static IsLoaded forThis(WebDriver driver) {
        return new IsLoaded(driver, null);
    }

    public static IsLoaded forThis(WebDriver driver, SearchContext element) {
        return new IsLoaded(driver, element);
    }

    public IsLoaded switchToDefaultFrame() throws Error {
        try {
            driver.switchTo().defaultContent();
        } catch (WebDriverException e) {
            throw new AssertionError("setDefaultFrame " + e);
        }
        return this;
    }

    public IsLoaded switchToFrame(WebElement element) {
        try {
            driver.switchTo().frame(element);
        } catch (WebDriverException e) {
            throw new AssertionError("setFrame " + e);
        }
        return this;
    }

    public IsLoaded whenTitleIs(String expectedTitle) {
        String title;
        try {
            title = driver.getTitle();
            if (title.equalsIgnoreCase(expectedTitle)) {
                return this;
            } else {
                throw new AssertionError("whenTitleIs. expected: '" + expectedTitle + "', actual: '" + title + "'");
            }
        } catch (WebDriverException e) {
            throw new AssertionError("whenTitleIs. expected: '" + expectedTitle + "' " + e);
        }
    }

    public IsLoaded whenTitleIsAnyOf(ArrayList<String> expectedTitle, String description) {
        String title;
        try {
            title = driver.getTitle();
            if (expectedTitle.contains(title)) {
                return this;
            } else {
                throw new AssertionError("whenTitleIs. expected: '" + expectedTitle + "', actual: '" + title + "'");
            }
        } catch (WebDriverException e) {
            throw new AssertionError("whenTitleIs. expected: '" + expectedTitle + "' " + e);
        }
    }

    public IsLoaded whenTitleIsIgnoreCase(String expectedTitle) {
        String title;
        try {
            title = driver.getTitle();
            if (title.equalsIgnoreCase(expectedTitle)) {
                return this;
            } else {
                throw new AssertionError("whenTitleIsIgnoreCase. expected: '" + expectedTitle + "', actual: '" + title + "'");
            }
        } catch (WebDriverException e) {
            throw new AssertionError("whenTitleIsIgnoreCase. expected: '" + expectedTitle + "' " + e);
        }
    }

    public IsLoaded whenTitleContains(String expectedTitle) {
        String title;
        try {
            title = driver.getTitle();
            if (title.toLowerCase().contains(expectedTitle.toLowerCase())) {
                return this;
            } else {
                throw new AssertionError("whenTitleContains. expected: '" + expectedTitle + "', actual: '" + title + "'");
            }
        } catch (WebDriverException e) {
            throw new AssertionError("whenTitleContains. expected: '" + expectedTitle + "' " + e);
        }
    }

    public IsLoaded whenPageContainsText(String expectedText, String description) {
        String text;
        try {
            text = searchContext.findElement(By.tagName("body")).getText();
            if (text.contains(expectedText)) {
                return this;
            } else {
                throw new AssertionError("whenPageContainsText. " + description + ". expected: '" + expectedText + "', actual: '" + text + "'");
            }
        } catch (WebDriverException e) {
            throw new AssertionError("whenPageContainsText. " + description + ". expected: '" + expectedText + "' " + e);
        }
    }

    public IsLoaded whenElementTextIs(By usingBy, String expectedText, String description) {
        String text;
        try {
            text = searchContext.findElement(usingBy).getText();
            if (text.contains(expectedText)) {
                return this;
            } else {
                throw new AssertionError("whenElementTextIs. " + description + ". expected: '" + expectedText + "', actual: '" + text + "'");
            }
        } catch (WebDriverException e) {
            throw new AssertionError("whenTitleIs. " + description + ". expected: '" + expectedText + "' " + e);
        }
    }

    public IsLoaded whenElementTextIs(WebElement usingWebElement, String expectedText, String description) {
        String text;
        try {
            text = usingWebElement.getText();
            if (text.contains(expectedText)) {
                return this;
            } else {
                throw new AssertionError("whenElementTextIs. " + description + ". expected: '" + expectedText + "', actual: '" + text + "'");
            }
        } catch (WebDriverException e) {
            throw new AssertionError("WhenTitleIs. " + description + ". expected: '" + expectedText + "' " + e);
        }
    }

    public IsLoaded whenElementTextIs(WebElement usingWebElement, List<String> expectedText, String description) {
        String text;
        try {
            text = usingWebElement.getText();
            if (expectedText.contains(text)) {
                return this;
            } else {
                throw new AssertionError("whenElementTextIs. " + description + ". expected: '" + expectedText + "', actual: '" + text + "'");
            }
        } catch (WebDriverException e) {
            throw new AssertionError("WhenTitleIs. " + description + ". expected: '" + expectedText + "' " + e);
        }
    }

    public IsLoaded whenElementTextContains(By usingBy, String expectedText, String description) {
        String text;
        try {
            text = searchContext.findElement(usingBy).getText();
            if (text.contains(expectedText)) {
                return this;
            } else {
                throw new AssertionError("whenElementTextContains. " + description + ". expected: '" + expectedText + "', actual: '" + text + "'");
            }
        } catch (WebDriverException e) {
            throw new AssertionError("whenElementTextContains. " + description + ". expected: '" + expectedText + "' " + e);
        }
    }

    public IsLoaded whenElementTextContains(WebElement usingWebElement, String expectedText, String description) {
        String text;
        try {
            text = usingWebElement.getText();
            if (text.contains(expectedText)) {
                return this;
            } else {
                throw new AssertionError("whenElementTextContains. " + description + ". expected: '" + expectedText + "', actual: '" + text + "'");
            }
        } catch (WebDriverException e) {
            throw new AssertionError("whenElementTextContains. " + description + ". expected: '" + expectedText + "' " + e);
        }
    }

    public IsLoaded whenElementTextContainsAnyOf(WebElement usingWebElement, ArrayList<String> expectedTextList, String description) {
        String text;
        try {
            text = usingWebElement.getText();
            if (expectedTextList.contains(text)) {
                return this;
            } else {
                throw new AssertionError("whenElementTextContains. " + description + ". expected any of: '" + expectedTextList + "', actual: '" + text + "'");
            }
        } catch (WebDriverException e) {
            throw new AssertionError("whenElementTextContains. " + description + ". expected any of: '" + expectedTextList + "' " + e);
        }
    }

    public IsLoaded whenElementTextContainsAnyOf(WebElement usingWebElement, List<String> expectedTextList, String description) {
        String text;
        try {
            text = usingWebElement.getText();
            for (String expectedText : expectedTextList) {
                if (text.contains(expectedText)) {
                    return this;
                }
            }
            throw new AssertionError("whenElementTextContains. " + description + ". expected any of: '" + expectedTextList + "', actual: '" + text + "'");
        } catch (WebDriverException e) {
            throw new AssertionError("whenElementTextContains. " + description + ". expected any of: '" + expectedTextList + "' " + e);
        }
    }

    public IsLoaded whenElementIsVisible(By usingBy, String description) {
        try {
            if (searchContext.findElement(usingBy).isDisplayed()) {
                return this;
            } else {
                throw new AssertionError(description + " is not visible");
            }
        } catch (WebDriverException e) {
            throw new AssertionError(description + " is not visible" + e);
        }
    }

    public IsLoaded whenElementIsVisible(WebElement usingWebElement, String description) {
        try {
            if (usingWebElement.isDisplayed()) {
                return this;
            } else {
                throw new AssertionError(description + " is not visible");
            }
        } catch (WebDriverException e) {
            throw new AssertionError(description + " is not visible" + e);
        }
    }

    public IsLoaded whenElementIsPresent(By usingBy, String description) {
        try {
            searchContext.findElement(usingBy).getLocation();
        } catch (WebDriverException e) {
            throw new AssertionError(description + " is not present" + e);
        }
        return this;
    }

    public IsLoaded whenElementIsPresent(WebElement usingWebElement, String description) {
        try {
            usingWebElement.getLocation();
        } catch (WebDriverException e) {
            throw new AssertionError(description + " is not present " + e);
        }
        return this;
    }

    public IsLoaded whenElementIsEnabled(By usingBy, String description) {
        try {
            if (searchContext.findElement(usingBy).isEnabled()) {
                return this;
            } else {
                throw new AssertionError(description + " is not enabled");
            }
        } catch (WebDriverException e) {
            throw new AssertionError(description + " is not enabled " + e);
        }
    }

    public IsLoaded whenElementIsEnabled(WebElement usingWebElement, String description) {
        try {
            if (usingWebElement.isEnabled()) {
                return this;
            } else {
                throw new AssertionError(description + " is not enabled");
            }
        } catch (WebDriverException e) {
            throw new AssertionError(description + " is not enabled " + e);
        }
    }
}


