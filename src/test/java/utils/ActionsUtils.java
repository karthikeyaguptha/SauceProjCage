package utils;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public final class ActionsUtils {

    private ActionsUtils() {
        // Prevent object creation
    }

    private static final ThreadLocal<Actions> actions = new ThreadLocal<>();

    private static Actions getActions() {
        if (actions.get() == null) {
            WebDriver driver = DriverManager.getDriver();
            actions.set(new Actions(driver));
        }
        return actions.get();
    }

    public static void hover(WebElement element) {
        getActions().moveToElement(element).perform();
    }

    public static void hoverWithOffset(WebElement element, int offsetX, int offsetY) {
        getActions().moveToElement(element, offsetX, offsetY).perform();
    }

    public static void click(WebElement element) {
        getActions().click(element).perform();
    }

    public static void rightClick(WebElement element) {
        getActions().contextClick(element).perform();
    }

    public static void doubleClick(WebElement element) {
        getActions().doubleClick(element).perform();
    }

    public static void dragAndDrop(WebElement source, WebElement target) {
        getActions().dragAndDrop(source, target).perform();
    }

    public static void clickAndHold(WebElement element) {
        getActions().clickAndHold(element).perform();
    }

    public static void release() {
        getActions().release().perform();
    }

    public static void sendKeys(Keys key) {
        getActions().sendKeys(key).perform();
    }

    public static void keyDown(Keys key) {
        getActions().keyDown(key).perform();
    }

    public static void keyUp(Keys key) {
        getActions().keyUp(key).perform();
    }
}
