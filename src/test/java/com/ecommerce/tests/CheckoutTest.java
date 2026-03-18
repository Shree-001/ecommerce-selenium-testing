package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.CheckoutPage;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductPage;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, priority = 1)
    @Description("Verify complete checkout flow")
    public void testCompleteCheckoutFlow() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("testuser_shree@gmail.com", "Test@1234");
        
        getDriver().get("https://automationexercise.com/products");
        ProductPage productPage = new ProductPage(getDriver());
        productPage.addFirstProductToCart();
        productPage.viewCartAfterAdd();

        CartPage cartPage = new CartPage(getDriver());
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.addOrderComment("Please deliver fast");
        checkoutPage.clickPlaceOrder();
        
        checkoutPage.fillPaymentDetails("Test User", "4111111111111111", "123", "12", "2026");
        checkoutPage.clickPayAndConfirm();

        Assert.assertTrue(checkoutPage.isOrderSuccessful(), "Order should be placed successfully");
    }

    @Test(groups = {"regression"}, priority = 2)
    @Description("Verify checkout without login")
    public void testCheckoutWithoutLogin() {
        getDriver().get("https://automationexercise.com/products");
        ProductPage productPage = new ProductPage(getDriver());
        productPage.addFirstProductToCart();
        productPage.viewCartAfterAdd();

        CartPage cartPage = new CartPage(getDriver());
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.clickRegisterLoginOnModal();

        Assert.assertTrue(getDriver().getCurrentUrl().contains("login"), "Should be redirected to login page");
    }

    @Test(groups = {"regression"}, priority = 3)
    @Description("Verify order confirmation message format")
    public void testOrderConfirmationMessage() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("testuser_shree@gmail.com", "Test@1234");
        
        getDriver().get("https://automationexercise.com/products");
        ProductPage productPage = new ProductPage(getDriver());
        productPage.addFirstProductToCart();
        productPage.viewCartAfterAdd();

        CartPage cartPage = new CartPage(getDriver());
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.clickPlaceOrder();
        
        checkoutPage.fillPaymentDetails("Test User", "4111111111111111", "123", "12", "2026");
        checkoutPage.clickPayAndConfirm();

        Assert.assertTrue(checkoutPage.getSuccessMessage().toLowerCase().contains("order has been confirmed") || 
                          checkoutPage.getSuccessMessage().toLowerCase().contains("order placed") ||
                          checkoutPage.getSuccessMessage().toLowerCase().contains("success"), 
                          "Success message should be displayed correctly");
    }

    @Test(groups = {"regression"}, priority = 4)
    @Description("Verify adding order comment during checkout")
    public void testAddCommentDuringCheckout() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("testuser_shree@gmail.com", "Test@1234");
        
        getDriver().get("https://automationexercise.com/products");
        ProductPage productPage = new ProductPage(getDriver());
        productPage.addFirstProductToCart();
        productPage.viewCartAfterAdd();

        CartPage cartPage = new CartPage(getDriver());
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.addOrderComment("Test comment addition");
        checkoutPage.clickPlaceOrder();
        
        checkoutPage.fillPaymentDetails("Test User", "4111111111111111", "123", "12", "2026");
        checkoutPage.clickPayAndConfirm();

        Assert.assertTrue(checkoutPage.isOrderSuccessful(), "Order with comment should be successful");
    }
}
