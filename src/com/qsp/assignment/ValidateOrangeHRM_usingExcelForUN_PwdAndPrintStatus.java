package com.qsp.assignment;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidateOrangeHRM_usingExcelForUN_PwdAndPrintStatus {
	public static void main(String[] args) throws IOException, InterruptedException {
		FileInputStream fis = new FileInputStream("./Data/OrangeHrmCommonData.properties.txt");
		Properties p = new Properties();
		p.load(fis);
		String url = p.getProperty("Url");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(url);
		
		FileInputStream fis1 = new FileInputStream("./Data/OrangeHRM_TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		int lastRow = wb.getSheet("Sheet1").getLastRowNum();
		
		for(int i = 1; i<=lastRow;i++)
		{
			String username = wb.getSheet("Sheet1").getRow(i).getCell(0).getStringCellValue();
			String pwd = wb.getSheet("Sheet1").getRow(i).getCell(0).getStringCellValue();
			driver.findElement(By.name("username")).sendKeys(username);Thread.sleep(2000);
			driver.findElement(By.name("password")).sendKeys(pwd);Thread.sleep(2000);
			driver.findElement(By.xpath("//button[text()=' Login ']")).click();Thread.sleep(2000);
			try {
				driver.findElement(By.className("oxd-userdropdown-name")).click(); Thread.sleep(2000);
				driver.findElement(By.linkText("Logout")).click();
				Thread.sleep(2000);
				wb.getSheet("Sheet1").getRow(i).createCell(2).setCellValue("Pass");
				//status = "Pass";
			}
			catch (NoSuchElementException e) {
				wb.getSheet("Sheet1").getRow(i).createCell(2).setCellValue("Fail");
			}
		}
		FileOutputStream fos = new FileOutputStream("./Data/OrangeHRM_TestData.xlsx");
		wb.write(fos);
		Thread.sleep(5000);
	}
}
