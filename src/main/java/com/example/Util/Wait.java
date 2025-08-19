package com.example.Util;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wait {
    
    public static void Visibility(By locator){

    WebDriverWait wait = new WebDriverWait(DriversFactory.drivers,Duration.ofSeconds(15));
    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    public static void PageLoads(WebDriver driver){
            new WebDriverWait(DriversFactory.drivers,Duration.ofSeconds(10))
           .until(WebDriver ->((JavascriptExecutor) WebDriver)
           .executeScript("return document.readystate").equals("complete"));
    }


}
