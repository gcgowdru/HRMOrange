package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    // Initialize the properties from the config file
    public static void initProp() {
        prop = new Properties();
        try {
            FileInputStream ip = new FileInputStream("src/test/resources/config/config.properties");
            prop.load(ip);
        } catch (IOException e) {
            System.out.println("❌ Could not load config.properties file");
            e.printStackTrace();
        }
    }

    // Get a property value by key
    public static String getProperty(String key) {
        if (prop == null) {
            throw new IllegalStateException("Properties not initialized. Call ConfigReader.initProp() first.");
        }
        return prop.getProperty(key);
    }
}
