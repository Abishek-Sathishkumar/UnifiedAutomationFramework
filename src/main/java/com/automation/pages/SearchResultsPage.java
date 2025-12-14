package com.automation.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchResultsPage extends BasePage {
    // Product name shown in results
    @FindBy(xpath = "//div[@class='productinfo text-center']/p")
    private WebElement productName;

    // Add to Cart button (for future use)
    @FindBy(xpath = "//a[contains(text(),'Add to cart')]")
    private WebElement addToCartButton;

    @FindBy(xpath = "//button[contains(text(),'Continue Shopping')]")
    private WebElement continueShoppingBtn;

    // Verify product is displayed
    public boolean isProductDisplayed() {
        return productName.isDisplayed();
    }

    // Get product name text (for assertion)
    public String getProductName() {
        return getText(productName);
    }

    // Add product to cart (we’ll use this later)
    public void addToCart() {
        click(addToCartButton);
        click(continueShoppingBtn);
    }


}
