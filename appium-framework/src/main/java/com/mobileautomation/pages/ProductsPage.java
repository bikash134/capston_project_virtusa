package com.mobileautomation.pages;

import com.mobileautomation.base.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import java.util.List;

/** US_03 – Products screen page object */
public class ProductsPage extends BasePage {

    @AndroidFindBy(id = "com.example.app:id/rvProducts")
    private WebElement productsList;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.example.app:id/tvProductName']")
    private List<WebElement> productNames;

    @AndroidFindBy(id = "com.example.app:id/etSearch")
    private WebElement searchField;

    @Override
    public boolean isPageLoaded() { return isDisplayed(productsList); }

    public ProductsPage searchProduct(String name) {
        type(searchField, name);
        return this;
    }

    public int getProductCount() { return productNames.size(); }

    public ProductDetailsPage tapProduct(int index) {
        click(productNames.get(index));
        return new ProductDetailsPage();
    }
}
