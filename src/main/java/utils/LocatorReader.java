package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class LocatorReader {
    private Properties properties = new Properties();

    public LocatorReader(String pageName) {
        try (FileInputStream input = new FileInputStream("src/main/resources/locators/" + pageName + ".properties")) {
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load locator properties for " + pageName, e);
        }
    }

    public String get(String key) {
        return properties.getProperty(key);
    }
}
