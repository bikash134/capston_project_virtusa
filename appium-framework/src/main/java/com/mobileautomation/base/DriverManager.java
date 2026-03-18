package com.mobileautomation.base;

import com.mobileautomation.config.ConfigManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * US_02 / US_05 – Driver Lifecycle & Parallel Execution
 *
 * ThreadLocal<AndroidDriver> ensures each parallel thread has
 * its own driver instance — no shared state across devices.
 */
public class DriverManager {

    private static final Logger log = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<AndroidDriver> driverThread = new ThreadLocal<>();

    private DriverManager() {}

    /**
     * Initialise driver for the thread-local device.
     * @param deviceName key from devices.json, or null to use config defaults
     */
    public static void initDriver(String deviceName) {
        ConfigManager cfg = ConfigManager.getInstance();

        UiAutomator2Options options = new UiAutomator2Options();

        if (deviceName != null && cfg.getDeviceConfig(deviceName) != null) {
            var devNode = cfg.getDeviceConfig(deviceName);
            options.setDeviceName(devNode.get("deviceName").asText());
            options.setPlatformVersion(devNode.get("platformVersion").asText());
            options.setUdid(devNode.get("udid").asText());
            log.info("Using device config: {}", deviceName);
        } else {
            options.setDeviceName(cfg.getDeviceName());
            options.setPlatformVersion(cfg.getPlatformVersion());
        }

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setApp(cfg.getAppPath());
        options.setAppPackage("com.example.app");       // ← update to target app
        options.setAppActivity("com.example.app.MainActivity");
        options.setNoReset(false);
        options.setFullReset(false);
        options.setAutoGrantPermissions(true);

        try {
            URL serverUrl = new URL(cfg.getAppiumServerUrl());
            AndroidDriver driver = new AndroidDriver(serverUrl, options);
            driver.manage().timeouts().implicitlyWait(
                    Duration.ofSeconds(cfg.getImplicitWait()));
            driverThread.set(driver);
            log.info("Driver initialised for thread: {}", Thread.currentThread().getName());
        } catch (MalformedURLException e) {
            log.error("Invalid Appium server URL: {}", cfg.getAppiumServerUrl());
            throw new RuntimeException("Failed to initialise driver", e);
        }
    }

    public static AndroidDriver getDriver() {
        AndroidDriver driver = driverThread.get();
        if (driver == null) {
            throw new IllegalStateException("Driver not initialised. Call initDriver() first.");
        }
        return driver;
    }

    public static void quitDriver() {
        AndroidDriver driver = driverThread.get();
        if (driver != null) {
            try {
                driver.quit();
                log.info("Driver quit for thread: {}", Thread.currentThread().getName());
            } catch (Exception e) {
                log.warn("Error quitting driver: {}", e.getMessage());
            } finally {
                driverThread.remove();
            }
        }
    }
}
