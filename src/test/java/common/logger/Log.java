package common.logger;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.core.config.Configurator;

public class Log {

    // 1. Fixed: Used lowercase 'log' and correct Log4j2 imports
    private static final Logger log = LogManager.getLogger(Log.class);

    private enum LogLevel {FATAL, ERROR, WARN, INFO, DEBUG, TRACE}

    static {
        LogLevel level;
        try {
            level = LogLevel.valueOf(System.getProperty("log", "info").toUpperCase());
        } catch (IllegalArgumentException iae) {
            level = LogLevel.INFO;
        }

        switch (level) {
            case FATAL:
                Configurator.setRootLevel(Level.FATAL);
                break;
            case ERROR:
                Configurator.setRootLevel(Level.ERROR);
                break;
            case WARN:
                Configurator.setRootLevel(Level.WARN);
                break;
            case INFO:
                Configurator.setRootLevel(Level.INFO);
                break;
            case DEBUG:
                Configurator.setRootLevel(Level.DEBUG);
                break;
            case TRACE:
                Configurator.setRootLevel(Level.TRACE);
                break;
        }
    }

    // Static wrapper methods for your framework
    public static void info(String message) { log.info(message); }
    public static void error(String message) { log.error(message); }
    public static void debug(String message) { log.debug(message); }
    public static void warn(String message) { log.warn(message); }
    public static void trace(String message) { log.trace(message); }
}