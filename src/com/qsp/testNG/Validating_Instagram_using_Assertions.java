package com.qsp.testNG;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.beust.ah.A;

public class Validating_Instagram_using_Assertions {

//	@BeforeTest
//	void preCondition() {
//		
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		driver.get("https://www.instagram.com/");
//	}
	
	@Test
	void validateTitle() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://www.instagram.com/");
	String actualTitle = driver.getTitle();
	String expectedTitle = "Instagram";
	SoftAssert a = new SoftAssert();
	a.assertEquals(actualTitle, expectedTitle);
	a.assertAll();
	}
	
	@Test
	void validateLoginButton() {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.get("https://www.instagram.com/");
			driver.findElement(By.name("username")).sendKeys("tandoorimurgi");
			driver.findElement(By.name("password")).sendKeys("12345");
			WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
			boolean val = loginButton.isEnabled();
			SoftAssert a = new SoftAssert();
			a.assertTrue(val);
			a.assertAll();
			
	}
	
}
