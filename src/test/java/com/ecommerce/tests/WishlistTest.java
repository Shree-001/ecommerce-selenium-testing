package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.WishlistPage;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WishlistTest extends BaseTest {

    @Test(groups = {"regression"})
    @Description("Verify adding product to wishlist tracking")
    public void testAddProductTracking() {
        WishlistPage wishlist = new WishlistPage(getDriver());
        wishlist.addProductToWishlist("Blue Top");
        
        Assert.assertEquals(wishlist.getWishlistItemCount(), 1, "Wishlist should contain 1 item");
        Assert.assertFalse(wishlist.isWishlistEmpty(), "Wishlist should not be empty");
    }

    @Test(groups = {"regression"})
    @Description("Verify removing product from wishlist tracking")
    public void testRemoveProductTracking() {
        WishlistPage wishlist = new WishlistPage(getDriver());
        wishlist.addProductToWishlist("Blue Top");
        wishlist.removeItemAtIndex(0);
        
        Assert.assertTrue(wishlist.isWishlistEmpty(), "Wishlist should be empty after removal");
    }

    @Test(groups = {"regression"})
    @Description("Verify moving product from wishlist to cart")
    public void testCartTransferTracking() {
        WishlistPage wishlist = new WishlistPage(getDriver());
        wishlist.addProductToWishlist("Summer Dress");
        wishlist.moveItemToCart(0);
        
        Assert.assertTrue(wishlist.isWishlistEmpty(), "Wishlist should be empty after moving to cart");
    }

    @Test(groups = {"regression"})
    @Description("Verify multiple products in wishlist tracking")
    public void testMultipleProductTracking() {
        WishlistPage wishlist = new WishlistPage(getDriver());
        wishlist.addProductToWishlist("Blue Top");
        wishlist.addProductToWishlist("Summer Dress");
        wishlist.addProductToWishlist("Winter Jacket");
        
        Assert.assertEquals(wishlist.getWishlistItemCount(), 3, "Wishlist should contain 3 items");
    }
}
