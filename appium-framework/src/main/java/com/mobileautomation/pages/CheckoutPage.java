package com.mobileautomation.pages;
import com.mobileautomation.base.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class CheckoutPage extends BasePage {
    @AndroidFindBy(id = "com.example.app:id/tvOrderSummary") private WebElement orderSummary;
    @AndroidFindBy(id = "com.example.app:id/btnPlaceOrder")  private WebElement placeOrderBtn;
    @AndroidFindBy(id = "com.example.app:id/tvConfirmation") private WebElement confirmationMsg;
    @Override public boolean isPageLoaded()   { return isDisplayed(orderSummary); }
    public String placeOrderAndGetConfirmation() {
        click(placeOrderBtn);
        return getText(confirmationMsg);
    }
}
