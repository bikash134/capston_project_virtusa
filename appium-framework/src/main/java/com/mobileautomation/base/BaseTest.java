package com.mobileautomation.base;

import com.mobileautomation.listeners.ExtentReportListener;
import com.mobileautomation.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.*;

/**
 * US_04 / US_05 – Test Lifecycle Management
 *
 * All test classes extend BaseTest to get:
 *  • Driver init / teardown per test method
 *  • Screenshot capture on failure
 *  • Device parameterisation via @Parameters for parallel runs
 */
@Listeners(ExtentReportListener.class)
public abstract class BaseTest {

    protected static final Logger log = LogManager.getLogger(BaseTest.class);

    /**
     * Called before each test method.
     * deviceName is injected by TestNG from testng-parallel.xml
     */
    @BeforeMethod(alwaysRun = true)
    @Parameters("deviceName")
    public void setUp(@Optional("default") String deviceName) {
        log.info("=== Setting up driver | Device: {} | Thread: {} ===",
                deviceName, Thread.currentThread().getName());
        DriverManager.initDriver(deviceName);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            log.error("Test FAILED: {}", result.getName());
            String screenshotPath = ScreenshotUtil.captureScreenshot(result.getName());
            // Attach to Extent report via listener
            ExtentReportListener.addScreenshot(screenshotPath);
        }
        DriverManager.quitDriver();
        log.info("=== Driver quit | Thread: {} ===", Thread.currentThread().getName());
    }
}
