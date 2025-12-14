package com.automation.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
    @FindBy(xpath="//a[contains(text(),'Signup / Login')]")
    private WebElement signupLogin;

    @FindBy(xpath="//a[@href='/products']")
    private WebElement productsTab;

    public void clickSignupLogin()
    {
        click(signupLogin);
    }

    public void clickProductTab()
    {
        click(productsTab);
    }

}
