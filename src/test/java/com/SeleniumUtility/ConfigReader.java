package com.SeleniumUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    public static Properties prop;

    public static void loadProperties() {

        try {
            FileInputStream fis = new FileInputStream("config.properties");

            prop = new Properties();
            prop.load(fis);

            fis.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return prop.getProperty(key);
    }
}