package com.example.Pages;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;

import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.example.Util.DriversFactory;
import static com.example.Util.DriversFactory.drivers;
import com.example.Util.Extent;

public class Base {

    @Parameters("browser")
    @BeforeClass
    public void setup(String browser){
        DriversFactory.getdriver(browser);
        drivers.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        System.out.println(".");
        drivers.manage().window().maximize();
       // DOMConfig
    }

    // @AfterSuite
    // public void tearDown(){
    //     //drivers.quit();
    //     ExtentReports extent = Extent.createInstance();
    //     extent.flush();
    // }



}
