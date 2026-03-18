package com.mobileautomation.tests;

import com.aventstack.extentreports.Status;
import com.mobileautomation.base.BaseTest;
import com.mobileautomation.listeners.ExtentReportListener;
import com.mobileautomation.pages.HomePage;
import com.mobileautomation.pages.LoginPage;
import com.mobileautomation.utils.ExcelUtil;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

/**
 * US_04 – Test Case Design and Execution: Login feature
 *
 * Demonstrates:
 *  • Positive / negative test cases
 *  • Assertions (hard + soft)
 *  • Data-driven testing via @DataProvider + Excel
 *  • Page Object usage (no raw locators in tests)
 */
public class LoginTest extends BaseTest {

    // ── TC_01: Successful login ──────────────────────────────────────────

    @Test(
        description = "TC_01 - Valid credentials should navigate to Home screen",
        groups       = {"smoke", "regression"}
    )
    public void testSuccessfulLogin() {
        ExtentReportListener.log(Status.INFO, "Starting TC_01 — valid login");

        LoginPage loginPage = new LoginPage();
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page did not load");

        HomePage homePage = loginPage.login("user@example.com", "Password@123");

        Assert.assertTrue(homePage.isHomePageDisplayed(),
                "Home page not displayed after valid login");
        Assert.assertTrue(homePage.getWelcomeMessage().contains("Welcome"),
                "Welcome message missing on Home page");

        ExtentReportListener.log(Status.PASS, "TC_01 PASSED — user landed on Home screen");
    }

    // ── TC_02: Invalid credentials ───────────────────────────────────────

    @Test(
        description = "TC_02 - Invalid credentials should show error message",
        groups       = {"regression"}
    )
    public void testLoginWithInvalidCredentials() {
        ExtentReportListener.log(Status.INFO, "Starting TC_02 — invalid login");

        LoginPage loginPage = new LoginPage();
        loginPage.enterEmail("wrong@example.com")
                 .enterPassword("WrongPass")
                 .clickLoginExpectingFailure();

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message not displayed for invalid credentials");
        Assert.assertFalse(loginPage.getErrorMessage().isEmpty(),
                "Error message is empty");

        ExtentReportListener.log(Status.PASS, "TC_02 PASSED — error message shown");
    }

    // ── TC_03: Empty fields ──────────────────────────────────────────────

    @Test(
        description = "TC_03 - Empty email and password should show validation",
        groups       = {"regression"}
    )
    public void testLoginWithEmptyFields() {
        LoginPage loginPage = new LoginPage();
        loginPage.clickLoginExpectingFailure();

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Validation message not shown for empty fields");
        Assert.assertEquals(loginPage.getErrorMessage(), "Please enter your credentials",
                "Unexpected validation message");
    }

    // ── TC_04: Data-driven login (Excel) ─────────────────────────────────

    @DataProvider(name = "loginData", parallel = true)
    public Object[][] provideLoginData() {
        return ExcelUtil.getTestData(
                "src/test/resources/testdata/login_data.xlsx", "LoginTests");
    }

    @Test(
        description   = "TC_04 - Data-driven login test from Excel",
        dataProvider  = "loginData",
        groups        = {"regression", "dataDriven"}
    )
    @SuppressWarnings("unchecked")
    public void testLoginDataDriven(Map<String, String> data) {
        String email       = data.get("email");
        String password    = data.get("password");
        String expectedRes = data.get("expectedResult");   // PASS | FAIL
        String errorMsg    = data.get("expectedError");

        ExtentReportListener.log(Status.INFO,
                "Data row → email: " + email + " | expected: " + expectedRes);

        LoginPage loginPage = new LoginPage();

        if ("PASS".equalsIgnoreCase(expectedRes)) {
            HomePage homePage = loginPage.login(email, password);
            Assert.assertTrue(homePage.isHomePageDisplayed(),
                    "Home not shown for valid credentials: " + email);
        } else {
            loginPage.enterEmail(email).enterPassword(password).clickLoginExpectingFailure();
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error not shown for invalid credentials: " + email);
            if (errorMsg != null && !errorMsg.isEmpty()) {
                Assert.assertEquals(loginPage.getErrorMessage(), errorMsg,
                        "Wrong error message");
            }
        }
    }

    // ── TC_05: Navigate to register ──────────────────────────────────────

    @Test(
        description = "TC_05 - Register link should navigate to registration screen",
        groups       = {"smoke"}
    )
    public void testNavigateToRegister() {
        LoginPage loginPage = new LoginPage();
        var registerPage = loginPage.clickRegister();
        Assert.assertTrue(registerPage.isPageLoaded(),
                "Register page did not load");
    }
}
