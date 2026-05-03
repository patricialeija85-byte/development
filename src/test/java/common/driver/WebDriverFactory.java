package common.driver;

import common.logger.Log;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.configuration.ConfigurationConverter;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.configuration.AbstractConfiguration;



import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

public class WebDriverFactory {

    WebDriver driver;
    AbstractConfiguration config;
    DesiredCapabilities capabilities;

    private enum Browsers {CHROME, FIREFOX, IE, EDGE, REMOTE;}

    public WebDriverFactory(AbstractConfiguration config) {
        this.config = config;
    }

    public WebDriver getDriver() {

        Browsers browser;
        Proxy proxy = new Proxy();

        String browserType = config.getString("browser.type", StringUtils.EMPTY);
        String grid = config.getString("browser.grid", StringUtils.EMPTY);
        String proxyPac = config.getString("browser.proxy.autoConfigUrl", StringUtils.EMPTY);
        String proxyStr = config.getString("browser.proxy.manual", StringUtils.EMPTY);

        // select browser type

        try {
            browser = Browsers.valueOf(browserType.toUpperCase());
        } catch (IllegalArgumentException e) {
            browser = Browsers.CHROME;
        }

        // Extract browser capabilities
        final Map<String, String> browserCapabilities = (Map) ConfigurationConverter.getProperties(config.subset(String.format("browser.%s.capabilities", browser.name().toLowerCase())));

// Extract browser preferences
        final Map<String, String> browserPreferences = (Map) ConfigurationConverter.getProperties(config.subset(String.format("browser.%s.preferences", browser.name().toLowerCase())));

// Extract browser arguments
        final Map<String, String> browserArguments = (Map) ConfigurationConverter.getProperties(config.subset(String.format("browser.%s.arguments", browser.name().toLowerCase())));

        Log.trace(proxy.toJson().toString());

        if (!proxyStr.isEmpty()) {
            proxy.setSslProxy(proxyStr);
            proxy.setHttpProxy(proxyStr);
        } else if (!proxyPac.isEmpty()) {
            proxy.setProxyAutoconfigUrl(proxyPac);
        }

        capabilities = new DesiredCapabilities(browserCapabilities);

        for (Map.Entry<String, String> browserCapability : browserCapabilities.entrySet()) {
            capabilities.setCapability(browserCapability.getKey(), browserCapability.getValue());
        }

        if (!grid.isEmpty()) { // selenium grid

            URL remoteURL = null;
            try {
                remoteURL = new URL(grid);
            } catch (MalformedURLException e) {
                // Let RemoteWebDriver deal with this.
            }

            try {
                Log.trace("Remote Capabilities : " + capabilities.toString());
                driver = new RemoteWebDriver(remoteURL, capabilities);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            switch (browser) {

                case FIREFOX:

                    FirefoxOptions firefoxOptions = new FirefoxOptions().merge(capabilities);
                    for (Map.Entry<String, String> browserCapability : browserCapabilities.entrySet()) {
                        firefoxOptions.setCapability(browserCapability.getKey(), browserCapability.getValue());
                    }
                    if (!browserPreferences.isEmpty()) {

                        FirefoxProfile firefoxProfile = new FirefoxProfile();
                        for (Map.Entry<String, String> browserPreference : browserPreferences.entrySet()) {
                            firefoxProfile.setPreference(browserPreference.getKey(), browserPreference.getValue());
                        }

                        firefoxOptions.setProfile(firefoxProfile);
                    }

                    driver = new FirefoxDriver(firefoxOptions.merge(capabilities));
                    break;

                case IE:
                    WebDriverManager.iedriver().arch32().setup();
                    String driverExePath_IE = config.getString("browser.driverPath", StringUtils.EMPTY);
                    System.setProperty("webdriver.ie.driver", driverExePath_IE);
                    InternetExplorerOptions ieOptions = new InternetExplorerOptions();
                    ieOptions.ignoreZoomSettings();
                    ieOptions.disableNativeEvents();
                    ieOptions.introduceFlakinessByIgnoringSecurityDomains();
                    ieOptions.requireWindowFocus();
                    for (Map.Entry<String, String> browserCapability : browserCapabilities.entrySet()) {
                        ieOptions.setCapability(browserCapability.getKey(), browserCapability.getValue());
                    }
                    driver = new InternetExplorerDriver(ieOptions);
                    break;

                case EDGE:
                    WebDriverManager.edgedriver().setup();
                    String driverExePath = config.getString("browser.driverPath", StringUtils.EMPTY);
                    System.setProperty("webdriver.edge.driver", driverExePath);
                    EdgeOptions edgeOptions = new EdgeOptions();
                    for (Map.Entry<String, String> browserCapability : browserCapabilities.entrySet()) {
                        edgeOptions.setCapability(browserCapability.getKey(), browserCapability.getValue());
                    }
                    if (proxy.getProxyType() != Proxy.ProxyType.UNSPECIFIED) {
                        edgeOptions.setCapability("proxy", proxy);
                    }

                    edgeOptions.setCapability("args", "--headless");
                    driver = new EdgeDriver(edgeOptions);
                    Log.trace(edgeOptions.toJson().toString());
                    break;

                case CHROME:
                default:
                    WebDriverManager.chromedriver().setup();
                    //WebDriverManager.chromedriver().clearDriverCache().setup();
                    ChromeOptions chromeOptions = new ChromeOptions();
                    for (Map.Entry<String, String> browserCapability : browserCapabilities.entrySet()) {
                        chromeOptions.setCapability(browserCapability.getKey(), browserCapability.getValue());
                    }

                    // Proxy settings
                    if (proxy.getProxyType() != Proxy.ProxyType.UNSPECIFIED) {
                        chromeOptions.setCapability("proxy", proxy);
                    }

                    for (Map.Entry<String, String> browserArgument : browserArguments.entrySet()) {
                        chromeOptions.addArguments(browserArgument.getValue());
                    }

                    chromeOptions.setExperimentalOption("prefs", browserPreferences);
                    driver = new ChromeDriver(chromeOptions);
                    Log.trace(chromeOptions.toJson().toString());
            }
        }
        return driver;
    }
}

