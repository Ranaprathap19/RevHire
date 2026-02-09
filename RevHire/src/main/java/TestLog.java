import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TestLog {

    private static final Logger logger = LogManager.getLogger(TestLog.class);

    public static void main(String[] args) {

        logger.info("Application Started");
        logger.warn("This is a warning");
        logger.error("This is an error message");

    }
}
