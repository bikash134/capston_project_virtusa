package tests;

import base.BaseTest;
import pages.InventoryPage;
import pages.LoginPage;
import utils.GenericFunctions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private GenericFunctions genericFunctions;

    @BeforeMethod
    public void setupPages() {
        loginPage = new LoginPage(driver);

        inventoryPage = new InventoryPage(driver);
        genericFunctions = new GenericFunctions(driver);
    }


    //TC_01: Launch the URL and verify the page title.

    @Test(priority = 1, description = "Verify page title on launch")
    public void verifyPageTitle() {
        loginPage.navigateTo(url);
        String actualTitle = loginPage.getPageTitle();
        System.out.println("Actual Title: " + actualTitle);

        genericFunctions.captureScreenshot("TC01_VerifyTitle");
        Assert.assertEquals(actualTitle, "Swag Labs", "Page title mismatch!");
        System.out.println("TC_01 PASSED: Title verified as '" + actualTitle + "'");
    }


     //TC_02: Login with valid credentials and verify successful login.

    @Test(priority = 2, description = "Valid login test")
    @Parameters({"validUsername", "validPassword"})
    public void validLoginTest(String username, String password) {
        loginPage.navigateTo(url);

        String validUser = GenericFunctions.readParameter("validUsername", username);
        String validPwd  = GenericFunctions.readParameter("validPassword", password);

        loginPage.login(validUser, validPwd);
        genericFunctions.captureScreenshot("TC02_ValidLogin");

        // TC_05: Verify navigated to correct page and title for Positive Case
        boolean isInventoryDisplayed = inventoryPage.isInventoryPageDisplayed();
        Assert.assertTrue(isInventoryDisplayed, "Inventory page not displayed after valid login!");

        String currentUrl = inventoryPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory"), "URL does not contain 'inventory'!");

        String pageTitle = inventoryPage.getPageTitle();
        Assert.assertEquals(pageTitle, "Swag Labs", "Title mismatch after login!");

        System.out.println("TC_02 & TC_05 PASSED: Valid login successful. URL: " + currentUrl);
    }


    // TC_03: Login with invalid credentials and verify login fails.

    @Test(priority = 3, description = "Invalid login test")
    @Parameters({"invalidUsername", "invalidPassword"})
    public void invalidLoginTest(String username, String password) {
        loginPage.navigateTo(url);

        String invalidUser = GenericFunctions.readParameter("invalidUsername", username);
        String invalidPwd  = GenericFunctions.readParameter("invalidPassword", password);

        loginPage.login(invalidUser, invalidPwd);
        genericFunctions.captureScreenshot("TC03_InvalidLogin");

        // TC_06: Verify user is NOT navigated to the correct page for Negative Case
        boolean isErrorShown = loginPage.isErrorMessageDisplayed();
        Assert.assertTrue(isErrorShown, "Error message not shown for invalid login!");

        String errorText = loginPage.getErrorMessage();
        Assert.assertTrue(
            errorText.contains("Username and password do not match"),
            "Unexpected error message: " + errorText
        );

        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("inventory"),
            "User should NOT be on inventory page after invalid login!");

        System.out.println("TC_03 & TC_06 PASSED: Invalid login blocked. Error: " + errorText);
    }
}
