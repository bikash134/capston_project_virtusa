package com.mobileautomation.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.mobileautomation.config.ConfigManager;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * BasePage — Appium/Android-correct implementation.
 *
 * ROOT CAUSE of "Cannot resolve method 'getCurrentUrl()'" :
 *   getCurrentUrl(), getTitle(), navigate().to(url), driver.get(url)
 *   are Selenium *browser* methods. AndroidDriver does NOT have them
 *   because native Android apps have no URL bar.
 *
 *  NEVER use on AndroidDriver:
 *   X  driver.getCurrentUrl()
 *   X  driver.getTitle()
 *   X  driver.navigate().to("http://...")
 *   X  driver.get("http://...")
 *
 *  USE these Appium equivalents instead:
 *   V  driver.currentActivity()     -- which Activity is visible
 *   V  driver.getCurrentPackage()   -- which app is in foreground
 *   V  isPageLoaded()               -- element-based check per page
 *   V  driver.navigate().back()     -- back button (this one IS valid)
 */
public abstract class BasePage {

    protected final Logger log = LogManager.getLogger(getClass());
    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        int timeout = ConfigManager.getInstance().getExplicitWait();
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // ── Appium-correct screen state methods ─────────────────────────────
    // These REPLACE browser-only methods like getCurrentUrl() / getTitle()

    /** Returns current Android Activity, e.g. "com.example.app.LoginActivity" */
    protected String getCurrentActivity() {
        return driver.currentActivity();
    }

    /** Returns foreground app package, e.g. "com.example.app" */
    protected String getCurrentPackage() {
        return driver.getCurrentPackage();
    }

    /** True if the given activity name is currently on screen */
    protected boolean isCurrentActivity(String activityName) {
        String current = getCurrentActivity();
        return current != null && current.contains(activityName);
    }

    // ── Interactions ─────────────────────────────────────────────────────

    protected void click(WebElement element) {
        waitForClickability(element).click();
        log.debug("Clicked element");
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        log.debug("Clicked: {}", locator);
    }

    protected void type(WebElement element, String text) {
        waitForVisibility(element).clear();
        element.sendKeys(text);
        log.debug("Typed into element");
    }

    protected void type(By locator, String text) {
        WebElement el = waitForVisibility(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected String getText(WebElement element) {
        return waitForVisibility(element).getText().trim();
    }

    protected String getText(By locator) {
        return waitForVisibility(locator).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isEnabled(WebElement element) {
        try { return element.isEnabled(); } catch (Exception e) { return false; }
    }

    // ── Waits ─────────────────────────────────────────────────────────────

    protected WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickability(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected WebElement waitForClickability(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void waitForInvisibility(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected void waitForInvisibility(WebElement element) {
        wait.until(ExpectedConditions.invisibilityOf(element));
    }

    protected void hardWait(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // ── Android gestures ─────────────────────────────────────────────────

    protected void scrollDown() {
        Map<String, Object> args = new HashMap<>();
        args.put("left", 100); args.put("top", 300);
        args.put("width", 400); args.put("height", 600);
        args.put("direction", "down"); args.put("percent", 0.75);
        driver.executeScript("mobile: scrollGesture", args);
    }

    protected void scrollUp() {
        Map<String, Object> args = new HashMap<>();
        args.put("left", 100); args.put("top", 300);
        args.put("width", 400); args.put("height", 600);
        args.put("direction", "up"); args.put("percent", 0.75);
        driver.executeScript("mobile: scrollGesture", args);
    }

    protected void scrollToText(String text) {
        try {
            String uia = "new UiScrollable(new UiSelector().scrollable(true))" +
                         ".scrollIntoView(new UiSelector().text(\"" + text + "\"))";
            driver.findElement(By.xpath(
                "//*[@text='" + text + "']"));
        } catch (Exception e) {
            scrollDown();
        }
    }

    // navigate().back() IS valid on AndroidDriver — it presses the back button
    protected void pressBack() {
        driver.navigate().back();
    }

    protected void hideKeyboard() {
        try { driver.hideKeyboard(); }
        catch (Exception e) { log.debug("Keyboard not present"); }
    }

    protected boolean isKeyboardShown() {
        try { return driver.isKeyboardShown(); }
        catch (Exception e) { return false; }
    }

    // ── Subclass contract ─────────────────────────────────────────────────

    /**
     * Implement by checking a key element's visibility — NOT getCurrentUrl().
     *
     * Example:
     *   public boolean isPageLoaded() {
     *       return isDisplayed(loginButton);
     *   }
     */
    public abstract boolean isPageLoaded();
}
