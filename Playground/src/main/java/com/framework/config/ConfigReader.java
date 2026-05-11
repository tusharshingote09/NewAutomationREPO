package com.framework.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader – singleton loader for config.properties.
 */
public class ConfigReader {

    private static final Logger log    = LogManager.getLogger(ConfigReader.class);
    private static final String FILE   = "src/main/resources/config.properties";
    private static ConfigReader instance;
    private final  Properties   props  = new Properties();

    private ConfigReader() {
        try (FileInputStream fis = new FileInputStream(FILE)) {
            props.load(fis);
            log.info("config.properties loaded.");
        } catch (IOException e) {
            throw new RuntimeException("Cannot load: " + FILE, e);
        }
    }

    public static synchronized ConfigReader getInstance() {
        if (instance == null) instance = new ConfigReader();
        return instance;
    }

    private String get(String key) {
        String v = props.getProperty(key);
        if (v == null || v.isBlank()) throw new RuntimeException("Missing property: " + key);
        return v.trim();
    }

    public String getUrl()      { return get("app.url"); }
    public String getUsername() { return get("app.username"); }
    public String getPassword() { return get("app.password"); }
    public String getBrowser()  { return get("browser"); }
    public boolean isHeadless() { return Boolean.parseBoolean(get("headless")); }
}
