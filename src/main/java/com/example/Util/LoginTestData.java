package com.example.Util;


import java.io.IOException;
import java.io.InputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class LoginTestData {

    @DataProvider(name = "logindata")
    public Object[][] Logindata() throws IOException{
   try{  
       InputStream input = getClass().getClassLoader().getResourceAsStream("Logintestdata.xlsx");
       Workbook wb = WorkbookFactory.create(input); 
       Sheet sh = wb.getSheetAt(0);

      int Rows = sh.getLastRowNum();
      System.out.println(Rows);
      Object [][] data = new Object[Rows][2];
      for(int i =1;i<=Rows;i++){
        Row row = sh.getRow(i);
        data[i-1][0] = row.getCell(0).getStringCellValue();
        data[i-1][1] = row.getCell(1).getStringCellValue();
      } 
      wb.close();
      return data;
    }
    catch(Exception e){
       e.printStackTrace();
       return new Object[0][0];
    }
    }
    

}
