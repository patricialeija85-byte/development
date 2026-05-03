package common.steps;

import org.apache.commons.configuration.CompositeConfiguration;
import org.apache.commons.configuration.ConfigurationException;
import org.apache.commons.configuration.PropertiesConfiguration;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.WebDriver;
import common.logger.Log;
import java.util.List;

public class World {

    public CompositeConfiguration context;
    public PropertiesConfiguration environment;
    public WebDriver driver;
    public StepReportData report;

    /**
     * Build 'World' object reading in external 'profiles' to create the 'environment'.
     * <p>
     * The environment is then made available in common.steps via the 'context' object.
     */
    public World() {

        String profileList;
        List<String> profiles;

        report = new StepReportData();

        profileList = System.getProperty("profile", StringUtils.EMPTY);
        context = new CompositeConfiguration();
        context.setDelimiterParsingDisabled(true);

        // Default
        if (profileList.isEmpty()) {
            profileList = System.getProperty("user.home") + "/automation_defaults.properties";
        }

        setEnvironment(profileList);

    }

    /**
     * Build 'environment' from comma delimited string of property files.
     *
     * @param profileList
     */
    public void setEnvironment(String profileList) {

        environment = new PropertiesConfiguration();
        environment.setDelimiterParsingDisabled(true);

        String[] profiles = profileList.split(",");

        // Read (load) in data from comma separated profile file paths.
        for (String profile : profiles) {
            if (!profile.isEmpty()) {
                try {
                    Log.trace("profile=" + profile);
                    environment.load(profile);
                } catch (ConfigurationException e) {
                    // ignore exception;
                    Log.trace("Failed to load Profile");
                }
            }
        }
        context.addConfiguration(environment);
    }
}