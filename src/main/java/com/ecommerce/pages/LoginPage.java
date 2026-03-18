package com.ecommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.ecommerce.utils.WaitUtils;

public class LoginPage {
    private WebDriver driver;

    @FindBy(css = "input[data-qa='login-email']")
    private WebElement loginEmailField;

    @FindBy(css = "input[data-qa='login-password']")
    private WebElement loginPasswordField;

    @FindBy(css = "button[data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(xpath = "//form[@action='/login']//p[contains(@style, 'color: red;')]")
    private WebElement loginErrorMsg;

    @FindBy(xpath = "//a[contains(text(), 'Logged in as')]")
    private WebElement loggedInUsername;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutLink;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String email, String password) {
        WaitUtils.untilVisible(driver, loginEmailField, 10).clear();
        loginEmailField.sendKeys(email);
        loginPasswordField.clear();
        loginPasswordField.sendKeys(password);
        WaitUtils.untilClickable(driver, loginButton, 10).click();
    }

    public String getLoginError() {
        return WaitUtils.untilVisible(driver, loginErrorMsg, 10).getText();
    }

    public boolean isLoggedIn() {
        try {
            return WaitUtils.untilVisible(driver, loggedInUsername, 10).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getLoggedInUsername() {
        return WaitUtils.untilVisible(driver, loggedInUsername, 10).getText().replace("Logged in as ", "").trim();
    }
    
    public void logout() {
        WaitUtils.untilClickable(driver, logoutLink, 10).click();
    }
}
