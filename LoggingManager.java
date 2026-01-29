/**
 * This class does the logging of the actions performed by the
 * system. 
 */
import java.util.logging.*;
public class LoggingManager {
    private Logger logger;

    public LoggingManager() {
        logger = Logger.getLogger(getClass().getName());
    }

    public void logEvent(Level level, String message) {
        logger.log(level, message);

    }

}