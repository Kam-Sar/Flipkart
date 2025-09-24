package com.flipkart.tests;

import com.flipkart.base.BaseTest;
import com.flipkart.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlipkartTest extends BaseTest {

    @Test
    public void testAddToCart() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isLogoDisplayed(), "Flipkart logo not displayed!");

        home.searchProduct("Macbook air m2");

        SearchResultsPage results = new SearchResultsPage(driver);
        results.clickFirstProduct();

        ProductPage product = new ProductPage(driver);
        product.switchToProductWindow();
        product.clickAddToCart();

        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.isItemInCart(), "Item not added to cart!");
    }
}
