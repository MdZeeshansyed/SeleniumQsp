package com.actiTime.Generic_Lib;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoA {
	@Test
	public void demo() throws IOException {
		File_Lib f = new File_Lib();
		String url = f.readPropertyData("url");
		String un = f.readPropertyData("username");
		String pwd = f.readPropertyData("password");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(url);
		driver.findElement(By.id("username")).sendKeys(un);
		driver.findElement(By.name("pwd")).sendKeys(pwd);
	}
	@Test
	public void demoA() throws EncryptedDocumentException, IOException {
		File_Lib f = new File_Lib();
		String data1 = f.readExcelData("Sheet1", 1, 1);
		System.out.println(data1);
		String data2 = f.readExcelData("Sheet1", 1,1);
		System.out.println(data2);
		String data3 = f.readExcelData("Sheet1", 1, 2);
		System.out.println(data3);
		f.writeDataIntoExcel("Sheet1", 1, 1, "Devil");
		f.writeDataIntoExcel("Sheet1", 1, 1, "Devil");
		f.writeDataIntoExcel("Sheet1", 1, 1, "Devil");
	}
}