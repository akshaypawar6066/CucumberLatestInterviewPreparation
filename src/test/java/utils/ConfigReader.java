package utils;

import java.io.FileInputStream;import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	   private static Properties properties;
	   
	   static {
		   loadProperties();
	   }
	
    private static void loadProperties() {
        properties = new Properties();
        String filePath = System.getProperty("user.dir")
                + "/src/test/resources/config.properties";

        try (FileInputStream fis = new FileInputStream(filePath)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException(
                "Failed to load config.properties from path: " + filePath, e
            );
        }
    }
    
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

}
