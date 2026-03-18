package com.mobileautomation.tests;

import com.mobileautomation.base.BaseTest;
import com.mobileautomation.pages.HomePage;
import com.mobileautomation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/** US_04 – Home screen tests */
public class HomeTest extends BaseTest {

    @Test(description = "TC_06 - Verify Home page elements after login", groups = {"smoke"})
    public void testHomePageElementsVisible() {
        HomePage home = new LoginPage().login("user@example.com", "Password@123");
        Assert.assertTrue(home.isHomePageDisplayed(), "Home page not displayed");
        Assert.assertFalse(home.getWelcomeMessage().isEmpty(), "Welcome message empty");
        Assert.assertFalse(home.getLoggedInUserName().isEmpty(), "Username not shown");
    }

    @Test(description = "TC_07 - Navigate to Products from Home", groups = {"regression"})
    public void testNavigateToProducts() {
        HomePage home = new LoginPage().login("user@example.com", "Password@123");
        var products = home.goToProducts();
        Assert.assertTrue(products.isPageLoaded(), "Products page did not load");
    }

    @Test(description = "TC_08 - Logout from Home navigates to Login", groups = {"smoke"})
    public void testLogout() {
        HomePage home = new LoginPage().login("user@example.com", "Password@123");
        LoginPage login = home.logout();
        Assert.assertTrue(login.isPageLoaded(), "Login page not shown after logout");
    }
}
