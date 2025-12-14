package com.automation.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
    @FindBy(xpath="//div[@class='login-form']//input[@type='email']")
    private WebElement emailAddress;

    @FindBy(xpath="//div[@class='login-form']//input[@type='password']")
    private WebElement passwordInput;

    @FindBy(xpath="//div[@class='login-form']//button[@type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//a[contains(text(),'Logged in as')]")
    private WebElement loggedInText;

    public boolean isLoginSuccessful() {
        return loggedInText.isDisplayed();
    }

    public void enterEmail(String email)
    {
        type(emailAddress,email);
    }
    public void enterPassword(String pass)
    {
        type(passwordInput,pass);
    }
    public void clickLogin()
    {
        click(loginButton);
    }

    public void login(String email,String password)
    {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }



}
