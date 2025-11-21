package com.actiTime.Generic_annotation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

@Listeners(com.actiTime.Generic_annotation.ListenerImplementation.class)
public class BaseClass {
	public static WebDriver driver;
	@BeforeClass(groups = {"SmokeTest", "RegressionTest"})
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://online.actitime.com/szeeshan/timetrack/enter.do");
//		driver.get("https://com");
		Reporter.log("openBrowser", true);
	}
	
	@BeforeMethod(groups = {"SmokeTest", "RegressionTest"})
	public void login() {
		driver.findElement(By.id("username")).sendKeys("syedzeeshanszxy@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("gHHNut4X");
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		Reporter.log("login", true);
	}
	@AfterMethod(groups = {"SmokeTest", "RegressionTest"})
	public void logout() {
		driver.findElement(By.id("logoutLink")).click();
	}
	
	@AfterClass(groups = {"SmokeTest", "RegressionTest"})
	public void closeBrowser() {
		driver.quit();
		Reporter.log("closeBrowser", true);
	}
}