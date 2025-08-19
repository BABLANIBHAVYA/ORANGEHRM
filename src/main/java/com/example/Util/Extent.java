package com.example.Util;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.AfterSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Extent implements ITestListener{
    public static ExtentReports extent;
    static ExtentTest test;

    static{
      extent = createInstance();
    }

    public static ExtentReports createInstance(){
       String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
       String folder = "Htmlfile" + timestamp;
       
       new File(folder).mkdirs();
       ExtentSparkReporter  spark = new ExtentSparkReporter(folder + "/ExtentReports.html");
       extent = new ExtentReports();
       extent.attachReporter(spark);
       return extent;
        
    }
    @Override
    public void onTestStart(ITestResult result){
      Object [] parameter = result.getParameters();
      test = extent.createTest(result.getMethod().getMethodName() +parameter[0]);
    }
    
    @Override
    public void onTestSuccess(ITestResult result){
     test.pass("Test is passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
      WebDriver driver = DriversFactory.drivers;
      try {
        String retryInfo = result.getMethod().getRetryAnalyzer(result) != null ? " | Retry Attempt" : "";
        test.info(retryInfo + result.getMethod().getCurrentInvocationCount());
        String screenshotpath = Screenshot.CaptureScreenshot(driver,result.getName());
        
        test.fail(result.getThrowable(),MediaEntityBuilder.createScreenCaptureFromPath(screenshotpath).build());
      } catch (java.io.IOException e) {
        test.fail("Test is failed, but screenshot could not be captured due to IOException: " + e.getMessage());
      }
    
    }

    
    @Override
    public void onFinish(ITestContext context){
        extent.flush();
    }
}
