package com.ecommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import com.ecommerce.utils.WaitUtils;

public class RegisterPage {
    private WebDriver driver;

    @FindBy(css = "input[data-qa='signup-name']")
    private WebElement nameField;

    @FindBy(css = "input[data-qa='signup-email']")
    private WebElement emailField;

    @FindBy(css = "button[data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(xpath = "//form[@action='/signup']//p[contains(@style, 'color: red;')]")
    private WebElement signupErrorMsg;

    @FindBy(id = "id_gender1")
    private WebElement titleMr;

    @FindBy(id = "id_gender2")
    private WebElement titleMrs;

    @FindBy(css = "input[data-qa='password']")
    private WebElement passwordField;

    @FindBy(css = "select[data-qa='days']")
    private WebElement dobDay;

    @FindBy(css = "select[data-qa='months']")
    private WebElement dobMonth;

    @FindBy(css = "select[data-qa='years']")
    private WebElement dobYear;

    @FindBy(id = "newsletter")
    private WebElement newsletter;

    @FindBy(id = "optin")
    private WebElement optinCheckbox;

    @FindBy(css = "input[data-qa='first_name']")
    private WebElement firstNameField;

    @FindBy(css = "input[data-qa='last_name']")
    private WebElement lastNameField;

    @FindBy(css = "input[data-qa='company']")
    private WebElement companyField;

    @FindBy(css = "input[data-qa='address']")
    private WebElement address1Field;

    @FindBy(css = "input[data-qa='address2']")
    private WebElement address2Field;

    @FindBy(css = "select[data-qa='country']")
    private WebElement countryDropdown;

    @FindBy(css = "input[data-qa='state']")
    private WebElement stateField;

    @FindBy(css = "input[data-qa='city']")
    private WebElement cityField;

    @FindBy(css = "input[data-qa='zipcode']")
    private WebElement zipcodeField;

    @FindBy(css = "input[data-qa='mobile_number']")
    private WebElement mobileField;

    @FindBy(css = "button[data-qa='create-account']")
    private WebElement createAccountButton;

    @FindBy(css = "h2[data-qa='account-created']")
    private WebElement accountCreatedMessage;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterSignupDetails(String name, String email) {
        WaitUtils.untilVisible(driver, nameField, 10).clear();
        nameField.sendKeys(name);
        emailField.clear();
        emailField.sendKeys(email);
        WaitUtils.untilClickable(driver, signupButton, 10).click();
    }

    public void fillRegistrationForm(String password, String firstName, String lastName, String address, String city, String state, String zipcode, String mobile) {
        WaitUtils.untilVisible(driver, titleMr, 10).click();
        passwordField.sendKeys(password);
        
        new Select(dobDay).selectByValue("1");
        new Select(dobMonth).selectByValue("1");
        new Select(dobYear).selectByValue("2000");

        newsletter.click();
        optinCheckbox.click();

        firstNameField.sendKeys(firstName);
        lastNameField.sendKeys(lastName);
        companyField.sendKeys("Test Company");
        address1Field.sendKeys(address);
        address2Field.sendKeys("Test Address 2");
        
        new Select(countryDropdown).selectByVisibleText("United States");
        
        stateField.sendKeys(state);
        cityField.sendKeys(city);
        zipcodeField.sendKeys(zipcode);
        mobileField.sendKeys(mobile);
    }

    public void clickCreateAccount() {
        WaitUtils.untilClickable(driver, createAccountButton, 10).click();
    }

    public boolean isAccountCreated() {
        try {
            return WaitUtils.untilVisible(driver, accountCreatedMessage, 10).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessMessage() {
        return WaitUtils.untilVisible(driver, accountCreatedMessage, 10).getText();
    }
    
    public String getSignupError() {
        return WaitUtils.untilVisible(driver, signupErrorMsg, 10).getText();
    }
}
