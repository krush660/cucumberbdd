package StepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hooks extends BaseClass {
    
    public static Logger log = LogManager.getLogger(StepDef.class);

    @Before
    public void setUp() {
        log.info("Setup-Sanity method executed..");
        // yaha browser initialization etc.
    }

    @After
    public void tearDown() {
        log.info("Tear Down method executed..");
        driver.quit();
        log.info("Browser closed by @After hook");
    }
}
