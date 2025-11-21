package com.qsp.assignment;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.xmlbeans.impl.xb.xsdschema.ImportDocument.Import;

public class assign {

	public static void main(String[] args) throws IOException {
	

		
		        Properties prop = new Properties();
		        FileReader reader = new FileReader("./Data/OrangeHrmCommonData.properties.txt");
		        prop.load(reader);
		        String url = prop.getProperty("url");

		        // Load Excel file
		        FileInputStream fis = new FileInputStream(new File(""));
		        Workbook workbook = new XSSFWorkbook(fis);
		        Sheet sheet = workbook.getSheetAt(0);

		        // Setup WebDriver
		        WebDriver driver = new ChromeDriver();
		        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		        // Loop through rows in Excel
		        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
		            Row row = sheet.getRow(i);

		            String username = row.getCell(0).getStringCellValue();
		            String password = row.getCell(1).getStringCellValue();

		            // Open URL
		            driver.get(url);

		            // Enter username and password
		            WebElement userField = driver.findElement(By.name("username"));
		            WebElement passField = driver.findElement(By.name("password"));
		            WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));

		            userField.sendKeys(username);
		            passField.sendKeys(password);
		            loginBtn.click();

		            // Check login success or failure
		            String status;
		            try {
		                driver.findElement(By.xpath("//h6[text()='Dashboard']"));
		                status = "Pass";
		            } catch (Exception e) {
		                status = "Fail";
		            }

		            // Write result back into Excel
		            Cell cell = row.createCell(2);
		            cell.setCellValue(status);
		        }

		        // Save Excel file
		        fis.close();
		        FileOutputStream fos = new FileOutputStream(new File("TestData.xlsx"));
		        workbook.write(fos);
		        fos.close();
		        workbook.close();

		        driver.quit();
		

	}

}
