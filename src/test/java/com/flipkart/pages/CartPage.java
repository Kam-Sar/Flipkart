package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;

    By cartItem = By.xpath("//a[contains(text(),'MacBook Air')]");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isItemInCart() {
        return driver.findElement(cartItem).isDisplayed();
    }
}
