package com.automation.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductsPage extends BasePage{

    @FindBy(id = "search_product")
    private WebElement searchBox;

    @FindBy(id="submit_search")
    private WebElement searchButton;

    public void searchProduct(String productName)
    {

        type(searchBox,productName);
        click(searchButton);

    }
}
