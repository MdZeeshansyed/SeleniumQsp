package com.qsp.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sendKeys_submit_method {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://fb.com");
		WebElement email = driver.findElement(By.id("email"));
		//WebElement password = driver.findElement(By.id("passContainer"));
		email.sendKeys("virat@123");
		email.sendKeys(Keys.CONTROL+"a");
		email.sendKeys(Keys.CONTROL+"c");
		driver.findElement(By.id("passContainer")).sendKeys(Keys.CONTROL+"v");
		//driver.findElement(By.id("password")).sendKeys(Keys.CONTROL+"v");
		Thread.sleep(2000);
		driver.findElement(By.name("login")).submit();
		driver.quit();
	}
}