package com.mobileautomation.pages;
import com.mobileautomation.base.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class RegisterPage extends BasePage {
    @AndroidFindBy(id = "com.example.app:id/etRegEmail")    private WebElement emailField;
    @AndroidFindBy(id = "com.example.app:id/etRegPassword") private WebElement passwordField;
    @AndroidFindBy(id = "com.example.app:id/etRegName")     private WebElement nameField;
    @AndroidFindBy(id = "com.example.app:id/btnRegister")   private WebElement registerButton;
    @Override public boolean isPageLoaded()                  { return isDisplayed(emailField); }
    public HomePage register(String name, String email, String pass) {
        type(nameField, name); type(emailField, email); type(passwordField, pass);
        click(registerButton);
        return new HomePage();
    }
}
