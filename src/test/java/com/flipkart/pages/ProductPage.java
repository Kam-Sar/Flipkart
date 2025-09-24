package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.Set;

public class ProductPage {
    WebDriver driver;

    By addToCartBtn = By.xpath("//button[text()='Add to cart']");
    By outOfStockMsg = By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div[2]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void switchToProductWindow() {
        String parent = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        for (String win : handles) {
            if (!win.equals(parent)) {
                driver.switchTo().window(win);
            }
        }
    }

    public void clickAddToCart() {
        try {
            if (driver.findElements(addToCartBtn).size() > 0) {
                driver.findElement(addToCartBtn).click();
                System.out.println("✅ Product added to cart successfully.");
            } else if (driver.findElements(outOfStockMsg).size() > 0) {
                System.out.println("⚠️ Product is Out of Stock, cannot add to cart.");
            } else {
                System.out.println("❌ Neither Add to Cart nor Out of Stock found!");
            }
        } catch (Exception e) {
            System.out.println("❌ Exception while adding to cart: " + e.getMessage());
        }
    }
}
