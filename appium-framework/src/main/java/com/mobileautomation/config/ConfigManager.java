package com.mobileautomation.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * US_05 – Configuration Management
 * Centralised config reader supporting both .properties and JSON formats.
 * Supports multi-device, multi-environment setups.
 */
public class ConfigManager {

    private static final Logger log = LogManager.getLogger(ConfigManager.class);
    private static ConfigManager instance;
    private static final Properties properties = new Properties();
    private static JsonNode deviceConfig;

    private ConfigManager() {
        loadProperties();
        loadDeviceConfig();
    }

    /** Singleton – thread-safe for parallel execution */
    public static synchronized ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    private void loadProperties() {
        String env = System.getProperty("env", "dev");
        String path = "src/test/resources/configs/config-" + env + ".properties";
        try (FileInputStream fis = new FileInputStream(path)) {
            properties.load(fis);
            log.info("Loaded config: {}", path);
        } catch (IOException e) {
            log.warn("Config file not found at {}, using defaults.", path);
        }
    }

    private void loadDeviceConfig() {
        String path = "src/test/resources/configs/devices.json";
        try {
            ObjectMapper mapper = new ObjectMapper();
            deviceConfig = mapper.readTree(new File(path));
            log.info("Loaded device config: {}", path);
        } catch (IOException e) {
            log.warn("devices.json not found: {}", e.getMessage());
        }
    }

    public String get(String key) {
        // System property overrides file property (useful for Jenkins CLI)
        return System.getProperty(key, properties.getProperty(key, ""));
    }

    public String get(String key, String defaultValue) {
        return System.getProperty(key, properties.getProperty(key, defaultValue));
    }

    public JsonNode getDeviceConfig(String deviceName) {
        if (deviceConfig == null) return null;
        return deviceConfig.get(deviceName);
    }

    // ── Convenience helpers ─────────────────────────────────────────────
    public String getAppiumServerUrl()  { return get("appium.server.url",  "http://127.0.0.1:4723"); }
    public String getAppPath()          { return get("app.path"); }
    public String getPlatformVersion()  { return get("platform.version",  "13"); }
    public String getDeviceName()       { return get("device.name",       "emulator-5554"); }
    public int    getImplicitWait()     { return Integer.parseInt(get("implicit.wait", "10")); }
    public int    getExplicitWait()     { return Integer.parseInt(get("explicit.wait", "20")); }
    public String getReportPath()       { return get("report.path",       "reports/ExtentReport.html"); }
    public boolean isParallelExecution(){ return Boolean.parseBoolean(get("parallel.execution", "false")); }
}
