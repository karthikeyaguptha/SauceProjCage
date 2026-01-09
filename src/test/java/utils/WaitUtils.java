package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

//    “WaitUtils avoids hard waits and reduces flaky failures using condition-based synchronization.”

    private WaitUtils() {
        // Prevent Object Creation
    }

    public static WebElement waitForVisibility(By locator) {
        WebDriverWait wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("timeout")))

        );
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    }

    public static  WebElement waitForClickable(By locator)
    {
        WebDriverWait wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("timeout")))
        );
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }


}
