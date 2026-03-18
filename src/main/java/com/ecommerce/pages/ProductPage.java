package com.ecommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.ecommerce.utils.WaitUtils;
import org.openqa.selenium.StaleElementReferenceException;

import java.util.ArrayList;
import java.util.List;

public class ProductPage {
    private WebDriver driver;

    @FindBy(css = ".productinfo p")
    private List<WebElement> productNames;

    @FindBy(css = ".add-to-cart")
    private List<WebElement> addToCartButtons;

    @FindBy(css = ".panel-body a")
    private List<WebElement> categoryLinks;

    @FindBy(css = "button.close-modal")
    private WebElement continueShoppingBtn;

    @FindBy(xpath = "//u[text()='View Cart']")
    private WebElement viewCartLink;

    @FindBy(css = "h2.title")
    private WebElement searchResultTitle;
    
    @FindBy(css = ".productinfo h2")
    private List<WebElement> productPrices;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public List<String> getAllProductNames() {
        List<String> names = new ArrayList<>();
        try {
            for (WebElement nameEl : productNames) {
                names.add(nameEl.getText());
            }
        } catch (StaleElementReferenceException e) {
            // Handled
        }
        return names;
    }

    public void addFirstProductToCart() {
        if (!addToCartButtons.isEmpty()) {
            WaitUtils.untilClickable(driver, addToCartButtons.get(0), 10).click();
        }
    }

    public void addProductToCartByName(String name) {
        for (int i = 0; i < productNames.size(); i++) {
            if (productNames.get(i).getText().equalsIgnoreCase(name)) {
                WaitUtils.untilClickable(driver, addToCartButtons.get(i * 2), 10).click(); 
                break;
            }
        }
    }

    public void clickCategoryByName(String category) {
        for (WebElement link : categoryLinks) {
            if (link.getText().trim().equalsIgnoreCase(category)) {
                WaitUtils.untilClickable(driver, link, 10).click();
                break;
            }
        }
    }

    public int getProductCount() {
        return productNames.size();
    }

    public void continueShoppingAfterAdd() {
        WaitUtils.untilClickable(driver, continueShoppingBtn, 10).click();
    }

    public void viewCartAfterAdd() {
        WaitUtils.untilClickable(driver, viewCartLink, 10).click();
    }
    
    public String getSearchResultTitle() {
        return WaitUtils.untilVisible(driver, searchResultTitle, 10).getText();
    }
}
