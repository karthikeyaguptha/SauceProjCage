package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.DriverManager;
import utils.WaitUtils;

public class LoginPage {

    private final WebDriver driver;

    //Locators
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");

    public  LoginPage()
    {
        this.driver = DriverManager.getDriver();
    }

    //Actions
    public void openApplication(String Url)
    {
        driver.get(Url);
    }
    public void enterUsername(String user) {
        WaitUtils.waitForVisibility(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        WaitUtils.waitForVisibility(password).sendKeys(pass);
    }

    public void clickLogin() {
        WaitUtils.waitForClickable(loginBtn).click();
    }

    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }


}
