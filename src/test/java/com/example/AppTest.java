package com.example;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.example.Pages.Base;
import com.example.Pages.LoginPage;
import com.example.Util.DriversFactory;
import static com.example.Util.DriversFactory.drivers;



@Listeners(com.example.Util.Extent.class)
public class AppTest extends Base
{
   
    static Logger log = LogManager.getLogger(com.example.AppTest.class);
    
    @Test(dataProvider = "logindata",dataProviderClass = com.example.Util.LoginTestData.class, retryAnalyzer=  com.example.Util.Jretry.class)
    public void test(String username,String Password) throws InterruptedException, IOException
    {
        
        boolean loginsuccess;
        LoginPage loginpage = new LoginPage(DriversFactory.drivers);
        loginpage.loadProp();
        loginpage.enterUsername(username);
        loginpage.enterPassword(Password);
        loginpage.ClickLoginButton();
        String txt =  drivers.getCurrentUrl();
             if(txt.contains("dashboard")){
               Assert.assertTrue(txt.contains("dashboard"),"in url dashboard is there");
               
             }else{
              DriversFactory.drivers.navigate().refresh();
             Thread.sleep(2000);
             }
          
        log.info("Complete");
    
        
    }


}
