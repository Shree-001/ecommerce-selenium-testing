package com.ecommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.ecommerce.utils.WaitUtils;

public class CheckoutPage {
    private WebDriver driver;

    @FindBy(id = "address_delivery")
    private WebElement addressDetails;

    @FindBy(css = "textarea.form-control")
    private WebElement commentBox;

    @FindBy(css = "a[href='/payment']")
    private WebElement placeOrderBtn;

    @FindBy(css = "input[data-qa='name-on-card']")
    private WebElement nameOnCardField;

    @FindBy(css = "input[data-qa='card-number']")
    private WebElement cardNumberField;

    @FindBy(css = "input[data-qa='cvc']")
    private WebElement cvcField;

    @FindBy(css = "input[data-qa='expiry-month']")
    private WebElement expiryMonthField;

    @FindBy(css = "input[data-qa='expiry-year']")
    private WebElement expiryYearField;

    @FindBy(css = "button[data-qa='pay-button']")
    private WebElement payAndConfirmBtn;

    @FindBy(css = "h2[data-qa='order-placed'] + p, #success_message, p[style*='font-size: 20px;']")
    private WebElement orderSuccessMessage;

    @FindBy(id = "form")
    private WebElement orderConfirmationSection;
    
    @FindBy(xpath = "//div[contains(@class, 'modal-content')]//u[text()='Register / Login']")
    private WebElement registerLoginModalBtn;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addOrderComment(String comment) {
        WaitUtils.untilVisible(driver, commentBox, 10).clear();
        commentBox.sendKeys(comment);
    }

    public void clickPlaceOrder() {
        WaitUtils.untilClickable(driver, placeOrderBtn, 10).click();
    }

    public void fillPaymentDetails(String name, String cardNum, String cvc, String month, String year) {
        WaitUtils.untilVisible(driver, nameOnCardField, 10).sendKeys(name);
        cardNumberField.sendKeys(cardNum);
        cvcField.sendKeys(cvc);
        expiryMonthField.sendKeys(month);
        expiryYearField.sendKeys(year);
    }

    public void clickPayAndConfirm() {
        WaitUtils.untilClickable(driver, payAndConfirmBtn, 10).click();
    }

    public boolean isOrderSuccessful() {
        try {
            return WaitUtils.untilVisible(driver, orderConfirmationSection, 15).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessMessage() {
        return WaitUtils.untilVisible(driver, orderConfirmationSection, 10).getText();
    }
    
    public void clickRegisterLoginOnModal() {
        WaitUtils.untilClickable(driver, registerLoginModalBtn, 10).click();
    }
}
