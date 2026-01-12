package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    //“ConfigReader externalizes environment configuration to avoid hardcoding values.”

    private ConfigReader(){
        // Prevents Object Creation
    }

    private static final Properties properties;

     static{

         try {
             String env = System.getProperty("env");

             if (env == null || env.isEmpty())
             {
                 env = "qa";
             }

             String filePath = "src/test/resources/config-"+env+".properties";

             FileInputStream fileInputStream = new FileInputStream("src/test/resources/config.properties");
             properties = new Properties();
             properties.load(fileInputStream);
         }catch (IOException e)
         {
             throw new RuntimeException("Failed to load config.properties file");
         }

    }

    public static String getProperty(String Key)
    {
        return properties.getProperty(Key);
    }
}
