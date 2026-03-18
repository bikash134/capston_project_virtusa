package com.mobileautomation.tests;

import com.mobileautomation.base.BaseTest;
import com.mobileautomation.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

/** US_04 – Product and Cart tests */
public class ProductTest extends BaseTest {

    @Test(description = "TC_09 - Products list is not empty", groups = {"smoke"})
    public void testProductsListNotEmpty() {
        ProductsPage products = new LoginPage()
                .login("user@example.com", "Password@123")
                .goToProducts();
        Assert.assertTrue(products.getProductCount() > 0, "Products list is empty");
    }

    @Test(description = "TC_10 - Add product to cart and verify", groups = {"regression"})
    public void testAddProductToCart() {
        CartPage cart = new LoginPage()
                .login("user@example.com", "Password@123")
                .goToProducts()
                .tapProduct(0)
                .addToCart();
        Assert.assertTrue(cart.isPageLoaded(), "Cart page not loaded");
        Assert.assertFalse(cart.getTotalPrice().isEmpty(), "Total price missing");
    }
}
