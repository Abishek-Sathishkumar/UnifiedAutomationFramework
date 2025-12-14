package com.automation.listeners;

import com.automation.utils.ExtentManager;
import com.automation.utils.ExtentTestManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentListeners implements ITestListener {
    private static ExtentReports extent;

    @Override
    public void onStart(ITestContext context){
        extent = ExtentManager.getExtentReport();
    }

    @Override
    public void onTestStart(ITestResult result)
    {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        ExtentTestManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result)
    {
        ExtentTestManager.getTest().pass("Test Passes");
    }

    @Override
    public void onTestFailure(ITestResult result)
    {
        ExtentTestManager.getTest().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result)
    {
        ExtentTestManager.getTest().skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context)
    {
        extent.flush();
    }
}
