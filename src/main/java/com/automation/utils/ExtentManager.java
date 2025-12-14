package com.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    private static ExtentReports extent;

    public static ExtentReports getExtentReport()
    {
        if ( extent == null)
        {
            //ExtentSparkReporter controls look and feel
            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
            spark.config().setReportName("Automation Test Report");
            spark.config().setDocumentTitle("Unified Automation framework");
            extent=new ExtentReports();
            extent.attachReporter(spark);

            // in this extent all are stored as key-value pair
            extent.setSystemInfo("OS",System.getProperty("os.name"));
            extent.setSystemInfo("Browser","Chrome");
            extent.setSystemInfo("Tester","Abishek");


        }
        return extent;
    }
}
