package com.qsp.Handle_Dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleDropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		driver.findElement(By.xpath("(//label[text()='Gender']/../..//input[@type='radio'])[1]")).click();
		driver.findElement(By.id("phone")).sendKeys("9824125125");
		WebElement countrycode = driver.findElement(By.id("country_code"));
		Select s1 = new Select(countrycode);
		s1.selectByIndex(2);
		WebElement country = driver.findElement(By.id("select3"));
		Select s2 = new Select(country);
		s2.selectByValue("India");
		WebElement state = driver.findElement(By.id("select5"));
		Select s3 = new Select(state);
		s3.selectByVisibleText("Karnataka");
		WebElement city = driver.findElement(By.xpath("//option[@id='optionCity']/.."));
		Select s4 = new Select(city);
		s4.selectByIndex(5);
		WebElement quantity = driver.findElement(By.id("select7"));
		Select s5 = new Select(quantity);
		s5.selectByIndex(2);
		driver.findElement(By.id("continuebtn")).click();Thread.sleep(5000);
		driver.quit();		
	}

}
