package com.mobileautomation.pages;
import com.mobileautomation.base.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {
    @AndroidFindBy(id = "com.example.app:id/tvCartTitle")
    private WebElement cartTitle;
    @AndroidFindBy(id = "com.example.app:id/btnCheckout")
    private WebElement checkoutButton;
    @AndroidFindBy(id = "com.example.app:id/tvTotalPrice")
    private WebElement totalPrice;

    @Override public boolean isPageLoaded() { return isDisplayed(cartTitle); }
    public String getTotalPrice()           { return getText(totalPrice); }
    public CheckoutPage proceedToCheckout() { click(checkoutButton); return new CheckoutPage(); }
}
