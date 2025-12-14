package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import com.automation.pages.SearchResultsPage;
import com.automation.utils.ConfigReader;
import com.automation.utils.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    @Test(groups = "ui")
    public void verifyUserCanSearch()
    {
        DriverFactory.getDriver().get(ConfigReader.get("url"));
        HomePage home = new HomePage();
        home.clickSignupLogin();
        LoginPage loginPage = new LoginPage();
        loginPage.login("userautomation@gmail.com","userautomation123");
        home.clickProductTab();
        ProductsPage productPage=new ProductsPage();
        productPage.searchProduct("Dress");
        SearchResultsPage searchResult=new SearchResultsPage();
        Assert.assertTrue(
                searchResult.isProductDisplayed(),
                "Search Failed , Product not displayed"
        );

        System.out.println("Product Found ,"+ searchResult.getProductName());
    }
}
