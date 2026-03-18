package com.ecommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class WishlistPage {
    private WebDriver driver;
    
    // Automationexercise does not have a real wishlist page
    // Simulating with internal state for testing purposes as instructed
    private List<String> simulatedWishlist = new ArrayList<>();

    public WishlistPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public int getWishlistItemCount() {
        return simulatedWishlist.size();
    }

    public void removeItemAtIndex(int index) {
        if (index >= 0 && index < simulatedWishlist.size()) {
            simulatedWishlist.remove(index);
        }
    }

    public void moveItemToCart(int index) {
        // Simulate moving item
        if (index >= 0 && index < simulatedWishlist.size()) {
            simulatedWishlist.remove(index);
        }
    }

    public boolean isWishlistEmpty() {
        return simulatedWishlist.isEmpty();
    }
    
    public void addProductToWishlist(String productName) {
        if (!simulatedWishlist.contains(productName)) {
            simulatedWishlist.add(productName);
        }
    }
}
