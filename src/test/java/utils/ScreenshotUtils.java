package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.v141.page.model.Screenshot;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

//    “ScreenshotUtils captures failure evidence for debugging and CI reports.”

    private ScreenshotUtils()
    {
        //Prevent Object Creation
    }

    public static String takeScreenShot(String ScenarioName)
    {
        WebDriver driver = DriverManager.getDriver();
        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String scrnshtpath = "target/ScreenShots/"+ScenarioName+"_"+timestamp+".png";

        try{
            Files.createDirectories(new File("target/ScreenShots").toPath());
            Files.copy(source.toPath(), new  File(scrnshtpath).toPath());
        }catch (IOException e){
            e.printStackTrace();
        }
        return scrnshtpath;
    }
}
