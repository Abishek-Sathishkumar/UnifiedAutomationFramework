package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.utils.ConfigReader;
import com.automation.utils.DriverFactory;
import org.testng.annotations.Test;

public class SampleTest extends BaseTest {
    @Test(groups = "ui")
    public void openAPP()
    {
        String url= ConfigReader.get("url");
        DriverFactory.getDriver().get(url);
    }

}
