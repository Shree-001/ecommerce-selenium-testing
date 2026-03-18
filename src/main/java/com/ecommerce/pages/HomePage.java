package com.ecommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.ecommerce.utils.WaitUtils;

public class HomePage {
    private WebDriver driver;

    @FindBy(css = "input#search_product")
    private WebElement searchBox;

    @FindBy(css = "button#submit_search")
    private WebElement searchBtn;

    @FindBy(css = "a[href='/login']")
    private WebElement navLogin;

    @FindBy(css = "a[href='/view_cart']")
    private WebElement navCart;

    @FindBy(css = "a[href='/test_cases'] + li a[href='/wishlist'], a[href='/wishlist']")
    private WebElement navWishlist;

    @FindBy(css = "img[alt='Website for automation practice']")
    private WebElement logo;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void searchProduct(String keyword) {
        WaitUtils.untilVisible(driver, searchBox, 10).sendKeys(keyword);
        WaitUtils.untilClickable(driver, searchBtn, 10).click();
    }

    public void clickLogin() {
        WaitUtils.untilClickable(driver, navLogin, 10).click();
    }

    public void clickCart() {
        WaitUtils.untilClickable(driver, navCart, 10).click();
    }

    public boolean isLogoDisplayed() {
        try {
            return WaitUtils.untilVisible(driver, logo, 10).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
