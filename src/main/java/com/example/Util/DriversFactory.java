package com.example.Util;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriversFactory {
    
      public static WebDriver drivers;
        
      public static  WebDriver getdriver(String browser){
        switch(browser.toLowerCase()){
            case "chrome" :
                System.setProperty("webdriver.chrome.driver","src\\main\\resources\\chromedriver.exe");
                drivers = new ChromeDriver();
                break;
            case "edge" :
            System.setProperty("webdriver.edge.driver","");
                drivers = new EdgeDriver();
                //drivers.manage().window().maximize();
                drivers.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                break;
                
            default:
            throw new IllegalArgumentException(browser);
        }
        return drivers;
         }

}
