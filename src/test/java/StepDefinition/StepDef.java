package StepDefinition;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageObject.AddNewCustomerPage;
import PageObject.LoginPage;
import PageObject.SearchCustomerPage;
import Utitlities.ReadConfig;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class StepDef extends BaseClass {

    @Before
    public void setup1() {
        readConfig = new ReadConfig();
        log = LogManager.getLogger("StepDef");

        System.out.println("Setup-Sanity method executed..");
        String browser = readConfig.getBrowser();

        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case "msedge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            default:
                driver = null;
        }

        log.fatal("Setup1 executed...");
    }

    @Given("User Launch Chrome browser")
    public void user_launch_chrome_browser() {
        loginPg = new LoginPage(driver);
        addNewCustPg = new AddNewCustomerPage(driver);
        SearchCustPg = new SearchCustomerPage(driver);

        log.info("chrome browser launched");
    }

    @When("User opens URL {string}")
    public void user_opens_url(String url) {
        driver.get(url);
        log.info("url opened");
    }

    @When("User enters Email as {string} and Password as {string}")
    public void user_enters_email_as_and_password_as(String emailadd, String password) {
        loginPg.enterEmail(emailadd);
        loginPg.enterPassword(password);
        log.info("email address and password entered");
    }

    @When("Click on Login")
    public void click_on_login() {
        loginPg.clickOnLoginButton();
        log.info("Clicked on login button");
    }

    @Then("Page Title should be {string}")
    public void page_title_should_be(String expectedTitle) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        boolean titleContains = wait.until(ExpectedConditions.titleContains(expectedTitle));
        
        if (titleContains) {
            log.info("Page title verified: " + driver.getTitle());
            Assert.assertTrue(true);
        } else {
            log.error("Expected: " + expectedTitle + " but got: " + driver.getTitle());
            Assert.fail("Title mismatch!");
        }
    }


    @When("User click on Log out link")
    public void user_click_on_log_out_link() {
        // Explicit wait for logout link to be clickable
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Now click safely
        loginPg.clickOnLogOutButton();
        log.info("user clicked on logout link.");
    }
    ////////////////////// Add new customer /////////////////////////

    @Then("User can view Dashboad")
    public void user_can_view_dashboad() {
        String actualTitle = addNewCustPg.getPageTitle();
        String expectedTitle = "Dashboard / nopCommerce administration";

        if (actualTitle.equals(expectedTitle)) {
            log.info("user can view dashboard test passed.");
            Assert.assertTrue(true);
        } else {
            log.warn("user can view dashboard test failed.");
            Assert.assertTrue(false);
        }
    }

    @When("User click on customers Menu")
    public void user_click_on_customers_menu() {
        addNewCustPg.clickOnCustomersMenu();
        log.info("customer menu clicked");
        sleep(2000);
    }

    @When("click on customers Menu Item")
    public void click_on_customers_menu_item() {
        addNewCustPg.clickOnCustomersMenuItem();
        log.info("customer menu item clicked");
        sleep(2000);
    }

    @When("click on Add new button")
    public void click_on_add_new_button() {
        addNewCustPg.clickOnAddnew();
        log.info("clicked on add new button.");
    }

    @Then("User can view Add new customer page")
    public void user_can_view_add_new_customer_page() {
        String actualTitle = addNewCustPg.getPageTitle();
        String expectedTitle = "Add a new customer / nopCommerce administration";

        if (actualTitle.equals(expectedTitle)) {
            log.info("User can view Add new customer page - passed");
            Assert.assertTrue(true);
        } else {
            log.warn("User can view Add new customer page - failed");
            Assert.assertTrue(false);
        }
    }

    @When("User enter customer info")
    public void user_enter_customer_info() {
        addNewCustPg.enterEmail(generateEMAILID() + "@gmail.com");
        addNewCustPg.enterPassword("test1");
        addNewCustPg.enterFirstName("Prachi");
        addNewCustPg.enterLastName("Gupta");
        addNewCustPg.enterGender("Female");
        addNewCustPg.enterDob("6/13/1988");
        addNewCustPg.enterCompanyName("CodeStudio");
        addNewCustPg.enterAdminContent("Admin content");
        addNewCustPg.enterManagerOfVendor("Vendor 1");
        log.info("customer information entered");
    }

    @When("click on Save button")
    public void click_on_save_button() {
        addNewCustPg.clickOnSave();
        log.info("clicked on save button");
    }

    @Then("User can view confirmation message {string}")
    public void user_can_view_confirmation_message(String expectedConfirmationMsg) {
        String bodyText = driver.findElement(By.tagName("Body")).getText();
        if (bodyText.contains(expectedConfirmationMsg)) {
            log.info("User can view confirmation message - passed");
            Assert.assertTrue(true);
        } else {
            log.warn("User can view confirmation message - failed");
            Assert.assertTrue(false);
        }
    }

    ////////////////// Search Customer ////////////////////////
    @When("Enter customer EMail")
    public void enter_customer_e_mail() {
        SearchCustPg.enterEmailAdd("victoria_victoria@nopCommerce.com");
        log.info("Email address entered");
    }

    @When("Click on search button")
    public void click_on_search_button() {
        SearchCustPg.clickOnSearchButton();
        log.info("Clicked on search button");
        sleep(2000);
    }

    @Then("User should found Email in the Search table")
    public void user_should_found_email_in_the_search_table() {
        String expectedEmail = "victoria_victoria@nopCommerce.com";

        if (SearchCustPg.searchCustomerByEmail(expectedEmail)) {
            log.info("User should found Email in the Search table - passed");
            Assert.assertTrue(true);
        } else {
            log.warn("User should found Email in the Search table - failed");
            Assert.assertTrue(false);
        }
    }

    @When("Enter customer FirstName")
    public void enter_customer_first_name() {
        SearchCustPg.enterFirstName("Victoria");
    }

    @When("Enter customer LastName")
    public void enter_customer_last_name() {
        SearchCustPg.enterLastName("Terces");
    }

    @Then("User should found Name in the Search table")
    public void user_should_found_name_in_the_search_table() {
        String expectedName = "Victoria Terces";

        if (SearchCustPg.searchCustomerByName(expectedName)) {
            Assert.assertTrue(true);
        } else {
            Assert.assertTrue(false);
        }
    }

    @After
    public void teardown(Scenario sc) {
        System.out.println("Tear Down method executed..");

        if (sc.isFailed()) {
            String fileWithPath = "C:\\Users\\hp\\OneDrive\\Desktop\\urvashi.png";
            TakesScreenshot scrShot = ((TakesScreenshot) driver);
            File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
            File destFile = new File(fileWithPath);

            try {
                FileUtils.copyFile(srcFile, destFile);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        driver.quit();
    }

    // Utility method for sleep
    private void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
