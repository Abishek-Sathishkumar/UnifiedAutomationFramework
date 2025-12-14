package com.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop;
    public static Properties initProperties() {
        prop = new Properties();
//        try {
//            FileInputStream ip = new FileInputStream("src/main/resources/config.properties");
//            prop.load(ip);
        try (InputStream input =
                     ConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("config.properties not found");
            }

            prop.load(input);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return prop;

    }
    public static String get(String key)
    {
        if(prop==null)
        {
            initProperties();
        }
        return prop.getProperty(key);
    }

    }


