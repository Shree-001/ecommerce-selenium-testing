package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.ProductPage;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductSearchTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    @Description("Verify searching for a valid product")
    public void testSearchValidProduct() {
        HomePage homePage = new HomePage(getDriver());
        homePage.searchProduct("dress");

        ProductPage productPage = new ProductPage(getDriver());
        Assert.assertTrue(productPage.getProductCount() > 0, "Products should be displayed");
        Assert.assertTrue(productPage.getSearchResultTitle().contains("SEARCHED PRODUCTS"), "Search title should be correct");
    }

    @Test(groups = {"regression"})
    @Description("Verify searching for an invalid product")
    public void testSearchInvalidProduct() {
        HomePage homePage = new HomePage(getDriver());
        homePage.searchProduct("xyznotexist12345");

        ProductPage productPage = new ProductPage(getDriver());
        Assert.assertEquals(productPage.getProductCount(), 0, "No products should be found");
    }

    @Test(groups = {"regression"})
    @Description("Verify filtering products by category")
    public void testFilterByCategory() {
        ProductPage productPage = new ProductPage(getDriver());
        getDriver().get("https://automationexercise.com/products");
        
        productPage.clickCategoryByName("WOMEN");
        productPage.clickCategoryByName("DRESS");
        
        Assert.assertTrue(getDriver().getCurrentUrl().contains("category_products"), "URL should contain category");
        Assert.assertTrue(productPage.getProductCount() > 0, "Products should be displayed for category");
    }

    @Test(groups = {"smoke"})
    @Description("Verify all products page")
    public void testBrowseAllProducts() {
        getDriver().get("https://automationexercise.com/products");
        ProductPage productPage = new ProductPage(getDriver());
        
        Assert.assertTrue(productPage.getProductCount() > 0, "Products list should be populated");
        Assert.assertFalse(productPage.getAllProductNames().isEmpty(), "Products should have names");
    }

    @Test(groups = {"regression"})
    @Description("Verify product detail page")
    public void testProductDetailPage() {
        getDriver().get("https://automationexercise.com/products");
        getDriver().navigate().to("https://automationexercise.com/product_details/1");
        
        Assert.assertTrue(getDriver().getPageSource().contains("Availability:"), "Product details should show availability");
        Assert.assertTrue(getDriver().getPageSource().contains("Condition:"), "Product details should show condition");
    }
}
