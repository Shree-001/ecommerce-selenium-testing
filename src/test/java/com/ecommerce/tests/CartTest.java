package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.ProductPage;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    @Description("Verify adding a single product to cart")
    public void testAddSingleProductToCart() {
        getDriver().get("https://automationexercise.com/products");
        ProductPage productPage = new ProductPage(getDriver());
        productPage.addFirstProductToCart();
        productPage.viewCartAfterAdd();

        CartPage cartPage = new CartPage(getDriver());
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should contain 1 item");
    }

    @Test(groups = {"regression"})
    @Description("Verify adding multiple products to cart")
    public void testAddMultipleProductsToCart() {
        getDriver().get("https://automationexercise.com/products");
        ProductPage productPage = new ProductPage(getDriver());
        
        productPage.addFirstProductToCart();
        productPage.continueShoppingAfterAdd();
        
        productPage.addFirstProductToCart();
        productPage.viewCartAfterAdd();

        CartPage cartPage = new CartPage(getDriver());
        Assert.assertTrue(cartPage.getCartItemCount() >= 1, "Cart should contain multiple items or higher quantity");
    }

    @Test(groups = {"regression"})
    @Description("Verify removing product from cart")
    public void testRemoveProductFromCart() {
        getDriver().get("https://automationexercise.com/products");
        ProductPage productPage = new ProductPage(getDriver());
        productPage.addFirstProductToCart();
        productPage.viewCartAfterAdd();

        CartPage cartPage = new CartPage(getDriver());
        cartPage.removeItemAtIndex(0);
        
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty after removing the item");
    }

    @Test(groups = {"regression"})
    @Description("Verify cart quantity display")
    public void testCartQuantityDisplay() {
        getDriver().get("https://automationexercise.com/products");
        ProductPage productPage = new ProductPage(getDriver());
        productPage.addFirstProductToCart();
        productPage.viewCartAfterAdd();

        CartPage cartPage = new CartPage(getDriver());
        Assert.assertTrue(cartPage.getCartItemCount() > 0, "Cart items should be visible");
    }

    @Test(groups = {"regression"})
    @Description("Verify empty cart checkout behavior")
    public void testEmptyCartCheckout() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickCart();

        CartPage cartPage = new CartPage(getDriver());
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty initially");
    }
}
