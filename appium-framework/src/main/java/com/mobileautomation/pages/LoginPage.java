package com.mobileautomation.pages;

import com.mobileautomation.base.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * US_03 – Page Object Model: Login Screen
 *
 * Encapsulates all UI elements and actions for the Login screen.
 * Tests NEVER reference raw locators — they call methods on this class.
 */
public class LoginPage extends BasePage {

    // ── Element declarations (@AndroidFindBy wired by PageFactory) ─────

    @AndroidFindBy(id = "com.example.app:id/etEmail")
    private WebElement emailField;

    @AndroidFindBy(id = "com.example.app:id/etPassword")
    private WebElement passwordField;

    @AndroidFindBy(id = "com.example.app:id/btnLogin")
    private WebElement loginButton;

    @AndroidFindBy(id = "com.example.app:id/tvForgotPassword")
    private WebElement forgotPasswordLink;

    @AndroidFindBy(id = "com.example.app:id/tvRegister")
    private WebElement registerLink;

    @AndroidFindBy(id = "com.example.app:id/tvErrorMessage")
    private WebElement errorMessage;

    private static final By LOADING_SPINNER =
            By.id("com.example.app:id/progressBar");

    // ── Page contract ───────────────────────────────────────────────────

    @Override
    public boolean isPageLoaded() {
        return isDisplayed(loginButton);
    }

    // ── Actions ─────────────────────────────────────────────────────────

    public LoginPage enterEmail(String email) {
        log.info("Entering email: {}", email);
        type(emailField, email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        log.info("Entering password");
        type(passwordField, password);
        return this;
    }

    public HomePage clickLogin() {
        log.info("Clicking Login button");
        click(loginButton);
        waitForInvisibility(LOADING_SPINNER);
        return new HomePage();
    }

    /** Expects login to fail — stays on LoginPage */
    public LoginPage clickLoginExpectingFailure() {
        log.info("Clicking Login (expecting failure)");
        click(loginButton);
        return this;
    }

    public LoginPage clickForgotPassword() {
        click(forgotPasswordLink);
        return this;
    }

    public RegisterPage clickRegister() {
        click(registerLink);
        return new RegisterPage();
    }

    // ── Queries ─────────────────────────────────────────────────────────

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }

    // ── Compound action (fluent builder pattern) ─────────────────────────

    public HomePage login(String email, String password) {
        return enterEmail(email)
               .enterPassword(password)
               .clickLogin();
    }
}
