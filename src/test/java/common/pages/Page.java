package common.pages;

import common.driver.WebDriverTools;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;
import org.openqa.selenium.support.pagefactory.DefaultFieldDecorator;
import org.openqa.selenium.support.pagefactory.ElementLocatorFactory;
import org.openqa.selenium.support.ui.SlowLoadableComponent;

import java.time.Clock;
import java.time.Duration;

public abstract class Page<T extends Page<T>> extends SlowLoadableComponent<T> {

    protected WebDriver driver;
    public WebDriverTools tools;

    protected ElementLocatorFactory finder;
    protected DefaultFieldDecorator decorator;

    /**
     * Page constructor.
     *
     * @param driver
     */
    public Page(WebDriver driver) {

        super(Clock.systemDefaultZone(), Duration.ofSeconds(60));
        this.driver = driver;
        finder = new DefaultElementLocatorFactory(this.driver);
        decorator = new DefaultFieldDecorator(finder);
        PageFactory.initElements(decorator, this);
        tools = new WebDriverTools(this.driver);
    }

    /**
     * Default to load() doing nothing.
     * <p>
     * Most common.pages tend to be navigated to, so this is a sensible default.
     */
    @Override
    protected void load() {
    }
}

