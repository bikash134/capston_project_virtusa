package com.mobileautomation.pages;

import com.mobileautomation.base.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * US_03 – Page Object Model: Home Screen
 */
public class HomePage extends BasePage {

    @AndroidFindBy(id = "com.example.app:id/tvWelcome")
    private WebElement welcomeText;

    @AndroidFindBy(id = "com.example.app:id/tvUserName")
    private WebElement userNameText;

    @AndroidFindBy(accessibility = "Search")
    private WebElement searchIcon;

    @AndroidFindBy(id = "com.example.app:id/btnLogout")
    private WebElement logoutButton;

    @AndroidFindBy(id = "com.example.app:id/bottomNavProducts")
    private WebElement productsNav;

    @AndroidFindBy(id = "com.example.app:id/bottomNavCart")
    private WebElement cartNav;

    @AndroidFindBy(id = "com.example.app:id/bottomNavProfile")
    private WebElement profileNav;

    @Override
    public boolean isPageLoaded() {
        return isDisplayed(welcomeText);
    }

    // ── Actions ─────────────────────────────────────────────────────────

    public ProductsPage goToProducts() {
        click(productsNav);
        return new ProductsPage();
    }

    public CartPage goToCart() {
        click(cartNav);
        return new CartPage();
    }

    public ProfilePage goToProfile() {
        click(profileNav);
        return new ProfilePage();
    }

    public LoginPage logout() {
        scrollToText("Logout");
        click(logoutButton);
        return new LoginPage();
    }

    // ── Queries ─────────────────────────────────────────────────────────

    public String getWelcomeMessage() {
        return getText(welcomeText);
    }

    public String getLoggedInUserName() {
        return getText(userNameText);
    }

    public boolean isHomePageDisplayed() {
        return isPageLoaded();
    }
}
