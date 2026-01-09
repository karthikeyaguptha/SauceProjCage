package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.DriverManager;
import utils.WaitUtils;

public class HomePage {

    private WebDriver driver;

    // Locators
    private By productsHeader = By.className("title");

    public HomePage() {
        this.driver = DriverManager.getDriver();
    }

    // Validations
    public boolean isHomePageDisplayed() {
        return WaitUtils.waitForVisibility(productsHeader)
                .getText()
                .equalsIgnoreCase("Products");
    }
}
