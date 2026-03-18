package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class GenericFunctions {

    private WebDriver driver;
    private static final String SCREENSHOT_DIR = "screenshots/";

    public GenericFunctions(WebDriver driver) {
        this.driver = driver;
        // Create screenshots directory if it doesn't exist
        new File(SCREENSHOT_DIR).mkdirs();
    }

    //Captures a screenshot and saves it with a timestamped filename.


    public String captureScreenshot(String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filePath = SCREENSHOT_DIR + testName + "_" + timestamp + ".png";

        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            FileUtils.copyFile(srcFile, destFile);
            System.out.println("Screenshot saved: " + filePath);
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }

        return filePath;
    }


    public static String readParameter(String paramName, String value) {
        System.out.println("Reading parameter [" + paramName + "] = " + value);
        return value != null ? value.trim() : "";
    }
}
