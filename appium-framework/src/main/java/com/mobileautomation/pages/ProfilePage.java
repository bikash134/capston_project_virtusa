package com.mobileautomation.pages;
import com.mobileautomation.base.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class ProfilePage extends BasePage {
    @AndroidFindBy(id = "com.example.app:id/tvProfileName") private WebElement profileName;
    @AndroidFindBy(id = "com.example.app:id/tvEmail")       private WebElement emailText;
    @Override public boolean isPageLoaded() { return isDisplayed(profileName); }
    public String getProfileName()          { return getText(profileName); }
    public String getEmail()                { return getText(emailText); }
}
