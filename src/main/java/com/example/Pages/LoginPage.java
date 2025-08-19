package com.example.Pages;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.example.Util.DriversFactory;

public class LoginPage extends Base  {
      
    WebDriver drivers;
    Properties prop= new Properties();
    By username;
    By Password;
    By Loginbutton;
   

    public LoginPage(WebDriver drivers){
          this.drivers = drivers;
    }
    
    public void loadProp(){
    try {

         //FileInputStream fis = new FileInputStream("Locators.properties");
         InputStream input = getClass().getClassLoader().getResourceAsStream("Locators.properties");
         prop.load(input);
         username = By.xpath(prop.getProperty("Username"));
         System.out.println(username);
         Password = By.xpath(prop.getProperty("Password"));
         Loginbutton = By.cssSelector(prop.getProperty("Loginbtn"));
      
    }
    catch(Exception e){
        e.printStackTrace();
    }
    }

      public void enterUsername(String user){
        if(username == null){
          throw  new IllegalArgumentException();
        }
    
        drivers.findElement(username).sendKeys(user);
    }
      
      public void enterPassword(String password){
         if(Password == null){
          throw  new IllegalArgumentException();
        }
        drivers.findElement(Password).sendKeys(password);
      }
      public void ClickLoginButton(){
         if(Loginbutton == null){
          throw  new IllegalArgumentException();
        }
        drivers.findElement(Loginbutton).click();
      }

      public  void dashboardlink() throws InterruptedException{
             String txt =  drivers.getCurrentUrl();
             if(!txt.contains("dashboard")){
             DriversFactory.drivers.navigate().refresh();
             Thread.sleep(2000);
             }else{
              Assert.assertTrue(txt.contains("dashboards"),"in url dashboard is there");
             }
          
        
        }
            
      
      
}
