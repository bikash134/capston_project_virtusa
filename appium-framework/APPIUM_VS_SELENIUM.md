# Appium vs Selenium — Method Reference

## The core problem

AndroidDriver extends AppiumDriver which extends RemoteWebDriver.
Some Selenium WebDriver methods exist on the class BUT are
meaningless for native apps and will throw errors at runtime.

## Method comparison table

| What you want to do       | WRONG (Selenium browser) | CORRECT (Appium Android)              |
|---------------------------|--------------------------|---------------------------------------|
| Know which screen is open | driver.getCurrentUrl()   | driver.currentActivity()              |
| Know which app is open    | driver.getTitle()        | driver.getCurrentPackage()            |
| Open a URL                | driver.get("https://…")  | N/A — launch app via capabilities     |
| Open a URL                | driver.navigate().to()   | N/A — use deeplink intent instead     |
| Go back                   | driver.navigate().back() | driver.navigate().back()  ✓ (valid)   |
| Refresh screen            | driver.navigate().refresh()| driver.runAppInBackground / relaunch |
| Check page loaded         | url.contains("login")    | isDisplayed(someElement)              |
| Find element              | driver.findElement(By…)  | driver.findElement(By…)  ✓ (valid)    |
| Take screenshot           | (TakesScreenshot)driver  | (TakesScreenshot)driver  ✓ (valid)    |
| Execute JS                | driver.executeScript()   | driver.executeScript("mobile: …")     |
| Swipe / scroll            | Actions class            | driver.executeScript("mobile: scrollGesture", …) |
| Hide keyboard             | N/A                      | driver.hideKeyboard()                 |

## Correct isPageLoaded() pattern

```java
// WRONG — getCurrentUrl() does not exist on AndroidDriver
public boolean isPageLoaded() {
    return driver.getCurrentUrl().contains("login");  // ERROR
}

// CORRECT — check a reliable element is visible
public boolean isPageLoaded() {
    return isDisplayed(loginButton);
}

// ALSO CORRECT — check activity name
public boolean isPageLoaded() {
    return isCurrentActivity("LoginActivity");
}
```

## Correct deep-link / navigation pattern

```java
// WRONG — no URL navigation on native apps
driver.get("myapp://login");   // may not work on AndroidDriver

// CORRECT — use Android intent
driver.executeScript("mobile: deepLink", Map.of(
    "url",    "myapp://login",
    "package","com.example.app"
));
```

## If you see this error in IntelliJ

  Cannot resolve method 'getCurrentUrl()'
  Cannot resolve method 'getTitle()'

Search your code for these strings and replace with the table above.
