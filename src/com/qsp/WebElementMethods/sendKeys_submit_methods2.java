package com.qsp.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sendKeys_submit_methods2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		WebElement email = driver.findElement(By.name("username"));
		WebElement pwd = driver.findElement(By.name("password"));
		
		email.sendKeys("Admin");
		pwd.sendKeys("admin123"+ Keys.ENTER);
		driver.quit();
	}        
}
