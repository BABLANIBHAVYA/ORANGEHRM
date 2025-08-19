package com.example.Util;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {
    
    public static String CaptureScreenshot(WebDriver driver,String screnshotname) throws IOException{
        String timestamp = new  SimpleDateFormat("yyyyMMdd_HHmmss").format( new Date());
        String folder = "Screenshot";
         new File(folder).mkdirs();
        String folderpath = folder +timestamp + screnshotname + ".png";
        //new File(folder).mkdir();
        File srcfile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcfile, new File(folderpath));
        return folderpath;

    }
}
