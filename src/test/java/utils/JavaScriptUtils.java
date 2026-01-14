package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptUtils {

    private JavaScriptUtils()
    {

    };

    private  static JavascriptExecutor js()
    {
        WebDriver driver = DriverManager.getDriver();
        return (JavascriptExecutor) driver;
    }


    // Scroll to webElement
    public static void scrollToElement(WebElement webElement)
    {
        js().executeScript("arguments[0].scrollIntoView(true);",webElement);
    }

    // Click using JavaScript
    public static void clickElement(WebElement webElement) {
        js().executeScript("arguments[0].click();", webElement);
    }

    // Set value using JavaScript
    public static void setValue(WebElement webElement, String value) {
        js().executeScript("arguments[0].value=arguments[1];", webElement, value);
    }

    // Scroll to bottom
    public static void scrollToBottom() {
        js().executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    // Scroll to top
    public static void scrollToTop() {
        js().executeScript("window.scrollTo(0, 0);");
    }

    // Highlight element (debugging)
    public static void highlightElement(WebElement element) {
        js().executeScript(
                "arguments[0].style.border='3px solid red'", element
        );
    }

}
