package com.example.Util;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;


public class Jretry implements IRetryAnalyzer {
    int count = 0;
    private final int maxcount = 3;
    @Override
     public boolean retry(ITestResult result){
        if(!result.isSuccess() && count<maxcount){
            count++;
            return true;
            
        }
           return false;
     }
    
}
