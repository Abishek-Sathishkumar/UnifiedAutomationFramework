package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import com.automation.utils.ConfigReader;
import com.automation.utils.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test(groups = "ui")
    public void verifyUserCanLogin()
    {
        //Open Application
        DriverFactory.getDriver().get(ConfigReader.get("url"));


        //navigate to website
        HomePage home = new HomePage();
        home.clickSignupLogin();

        //Perform login
        LoginPage loggingIn = new LoginPage();
        loggingIn.login("userautomation@gmail.com","userautomation123");

        //validation

        Assert.assertTrue(
                loggingIn.isLoginSuccessful(),
                "login failed: user is not logged in"

        );
    }

}
