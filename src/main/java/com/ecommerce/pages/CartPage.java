package com.ecommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.ecommerce.utils.WaitUtils;

import java.util.List;

public class CartPage {
    private WebDriver driver;

    @FindBy(css = "#cart_info_table tbody tr")
    private List<WebElement> cartItems;

    @FindBy(css = ".cart_delete a")
    private List<WebElement> removeButtons;

    @FindBy(css = ".cart_total_price")
    private List<WebElement> totalPriceElements;

    @FindBy(css = "a.check_out")
    private WebElement proceedToCheckoutBtn;

    @FindBy(id = "empty_cart")
    private WebElement emptyCartMsg;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public int getCartItemCount() {
        try {
            return cartItems.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void removeItemAtIndex(int index) {
        if (index >= 0 && index < removeButtons.size()) {
            WaitUtils.untilClickable(driver, removeButtons.get(index), 10).click();
        }
    }

    public String getTotalPrice() {
        if (!totalPriceElements.isEmpty()) {
            return totalPriceElements.get(0).getText();
        }
        return "";
    }

    public void proceedToCheckout() {
        WaitUtils.untilClickable(driver, proceedToCheckoutBtn, 10).click();
    }

    public boolean isCartEmpty() {
        try {
            return WaitUtils.untilVisible(driver, emptyCartMsg, 5).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
