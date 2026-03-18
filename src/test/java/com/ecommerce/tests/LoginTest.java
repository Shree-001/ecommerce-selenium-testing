package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.utils.ExcelUtils;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    @Description("Verify login with valid credentials")
    public void testValidLogin() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("testuser_shree@gmail.com", "Test@1234");

        Assert.assertTrue(loginPage.isLoggedIn(), "User should be logged in");
        Assert.assertNotNull(loginPage.getLoggedInUsername(), "Username should be visible");
    }

    @Test(groups = {"regression"})
    @Description("Verify login with invalid credentials")
    public void testInvalidLogin() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("wrong@test.com", "WrongPass123");

        Assert.assertTrue(loginPage.getLoginError().contains("Your email or password is incorrect"), "Error message should be shown");
    }

    @Test(groups = {"regression"})
    @Description("Verify login with empty email")
    public void testEmptyEmailLogin() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("", "Test@1234");
        
        Assert.assertFalse(loginPage.isLoggedIn(), "User should not be logged in");
    }

    @Test(groups = {"smoke", "regression"})
    @Description("Verify user can logout successfully")
    public void testLoginLogout() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("testuser_shree@gmail.com", "Test@1234");
        Assert.assertTrue(loginPage.isLoggedIn(), "User should be logged in");

        loginPage.logout();
        Assert.assertTrue(getDriver().getCurrentUrl().contains("login"), "Should be redirected to login page");
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        ExcelUtils excel = new ExcelUtils("src/test/resources/testdata/users.xlsx", "LoginData");
        return excel.getTestData();
    }

    @Test(dataProvider = "loginData", groups = {"regression"})
    @Description("Data driven test for multiple login scenarios")
    public void testLoginWithDataProvider(String email, String password, String expectedResult) {
        if (email == null) email = "";
        if (password == null) password = "";

        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(email, password);

        if ("success".equalsIgnoreCase(expectedResult)) {
            Assert.assertTrue(loginPage.isLoggedIn(), "Expected valid login to succeed");
            loginPage.logout();
        } else {
            Assert.assertFalse(loginPage.isLoggedIn(), "Expected invalid login to fail");
        }
    }
}
