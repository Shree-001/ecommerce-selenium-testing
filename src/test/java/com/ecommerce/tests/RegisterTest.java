package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.RegisterPage;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    @Description("Verify successful user registration")
    public void testSuccessfulRegistration() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        RegisterPage registerPage = new RegisterPage(getDriver());
        String uniqueEmail = "testuser_" + System.currentTimeMillis() + "@gmail.com";
        registerPage.enterSignupDetails("Test User", uniqueEmail);
        
        registerPage.fillRegistrationForm("Test@1234", "Test", "User", "123 Main St", "Cityville", "Stateland", "12345", "9876543210");
        registerPage.clickCreateAccount();

        Assert.assertTrue(registerPage.isAccountCreated(), "Account should be created successfully");
        Assert.assertTrue(registerPage.getSuccessMessage().contains("ACCOUNT CREATED!"), "Success message should be displayed");
    }

    @Test(groups = {"regression"})
    @Description("Verify registration with duplicate email")
    public void testDuplicateEmailRegistration() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        RegisterPage registerPage = new RegisterPage(getDriver());
        registerPage.enterSignupDetails("Test User", "testuser_shree@gmail.com");

        Assert.assertTrue(registerPage.getSignupError().contains("Email Address already exist!"), "Duplicate email error should be shown");
    }

    @Test(groups = {"regression"})
    @Description("Verify invalid email format validation")
    public void testInvalidEmailFormat() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        RegisterPage registerPage = new RegisterPage(getDriver());
        registerPage.enterSignupDetails("Test User", "notanemail");

        Assert.assertTrue(getDriver().getCurrentUrl().contains("login"), "Should not proceed to signup details page");
    }

    @Test(groups = {"regression"})
    @Description("Verify mandatory fields during registration")
    public void testMandatoryFieldsValidation() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        RegisterPage registerPage = new RegisterPage(getDriver());
        String uniqueEmail = "testmand_" + System.currentTimeMillis() + "@gmail.com";
        registerPage.enterSignupDetails("Test Mand", uniqueEmail);
        
        registerPage.clickCreateAccount();
        
        Assert.assertFalse(registerPage.isAccountCreated(), "Account should not be created with missing mandatory fields");
    }
}
