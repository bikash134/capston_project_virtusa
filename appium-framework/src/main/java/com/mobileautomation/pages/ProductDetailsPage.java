package com.mobileautomation.pages;
import com.mobileautomation.base.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class ProductDetailsPage extends BasePage {
    @AndroidFindBy(id = "com.example.app:id/tvProductTitle") private WebElement productTitle;
    @AndroidFindBy(id = "com.example.app:id/tvPrice")        private WebElement price;
    @AndroidFindBy(id = "com.example.app:id/btnAddToCart")   private WebElement addToCartBtn;
    @Override public boolean isPageLoaded() { return isDisplayed(productTitle); }
    public String getProductTitle()         { return getText(productTitle); }
    public String getPrice()                { return getText(price); }
    public CartPage addToCart()             { click(addToCartBtn); return new CartPage(); }
}
