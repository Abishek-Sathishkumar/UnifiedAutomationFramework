package com.automation.pages;

import com.automation.utils.DriverFactory;
import com.automation.utils.WaitUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    protected WebDriver driver;
    protected WaitUtils wait;

    public BasePage()
    {
        this.driver=DriverFactory.getDriver();
        this.wait=new WaitUtils(driver);
        PageFactory.initElements(driver,this);
    }
    protected void click(WebElement element){
        try{
            wait.waitForClickable(element);
            element.click();
        }catch(Exception e)
        {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();",element);
        }

    }
    protected void type(WebElement element,String text)
    {
        wait.waitForVisibility(element);
        element.sendKeys(text);
    }
    protected String getText(WebElement element)
    {
        wait.waitForVisibility(element);
        return element.getText();
    }




}
