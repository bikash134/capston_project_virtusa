package com.mobileautomation.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.mobileautomation.config.ConfigManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * US_06 – Reporting
 *
 * TestNG listener that builds an ExtentReports HTML report automatically.
 * Registered via @Listeners(ExtentReportListener.class) in BaseTest.
 */
public class ExtentReportListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(ExtentReportListener.class);

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    // ── Lifecycle ────────────────────────────────────────────────────────

    @Override
    public void onStart(ITestContext context) {
        String reportPath = ConfigManager.getInstance().getReportPath();

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("Mobile Automation Report");
        spark.config().setReportName("Android Appium Test Results");
        spark.config().setTimeStampFormat("dd-MM-yyyy HH:mm:ss");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("OS",           System.getProperty("os.name"));
        extent.setSystemInfo("Java",         System.getProperty("java.version"));
        extent.setSystemInfo("Platform",     "Android");
        extent.setSystemInfo("Environment",  ConfigManager.getInstance().get("env", "dev"));
        log.info("ExtentReports initialised → {}", reportPath);
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(
                result.getMethod().getMethodName(),
                result.getMethod().getDescription());
        testThread.set(test);
        log.info("Test started: {}", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        getTest().log(Status.PASS, "Test PASSED ✓");
        log.info("Test PASSED: {}", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        getTest().log(Status.FAIL, "Test FAILED ✗ — " + result.getThrowable());
        log.error("Test FAILED: {} | {}", result.getName(), result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        getTest().log(Status.SKIP, "Test SKIPPED — " + result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) extent.flush();
        log.info("Extent report flushed.");
    }

    // ── Helpers ──────────────────────────────────────────────────────────

    public static ExtentTest getTest() {
        return testThread.get();
    }

    public static void addScreenshot(String path) {
        try {
            getTest().addScreenCaptureFromPath(path);
        } catch (Exception e) {
            log.warn("Could not attach screenshot: {}", e.getMessage());
        }
    }

    public static void log(Status status, String message) {
        if (getTest() != null) getTest().log(status, message);
    }
}
