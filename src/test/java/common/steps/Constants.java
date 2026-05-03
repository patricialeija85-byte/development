package common.steps;

public class Constants {
    public static class Browser {

        public static final String password = System.getenv("AUTO_PASSWORD");
        public static final String username = System.getenv("AUTO_USERNAME");
        public static final String TEST_URL = "wolterskluwer.com";
        public static final String PREPROD_URL = "wolterskluwer.com";
        public static final int TIMEOUT_5 = 5;
        public static final int TIMEOUT_30 = 30;

        public static final String ENVIRONMENT = System.getProperty("env", "test");
    }

    public static String getUrlByEnv() {
        String env = System.getProperty("env", "test").toLowerCase();
        if (env.equals("preprod")) {
            return Browser.PREPROD_URL;
        }
        return Browser.TEST_URL; // Default to test URL if 'env' is not set or is invalid
    }
}
