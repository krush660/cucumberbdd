package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.By;

public class LoginPage {

    WebDriver ldriver;

    public LoginPage(WebDriver rDriver) {
        ldriver = rDriver;
        PageFactory.initElements(rDriver, this);
    }

    @FindBy(id = "Email")
    WebElement email;

    @FindBy(id="Password")
    WebElement password;

    @FindBy(xpath = "//button[@class='button-1 login-button']")
    WebElement LoginBtn;

    @FindBy(linkText = "Logout")
    WebElement logout;

    public void enterEmail(String emailAdd) {
        email.clear();
        email.sendKeys(emailAdd);
    }

    public void enterPassword(String pwd) {
        password.clear();
        password.sendKeys(pwd);
    }

    public void clickOnLoginButton() {
        LoginBtn.click();
    }

    public void clickOnLogOutButton() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(20));

        // Wait until the ajaxBusy overlay disappears
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("ajaxBusy")));

        // Wait until logout button is clickable
        wait.until(ExpectedConditions.elementToBeClickable(logout));

        // Now click on logout
        logout.click();
    }
}
