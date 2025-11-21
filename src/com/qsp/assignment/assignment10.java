package com.qsp.assignment;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class assignment10 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://careinsurance.com");
		driver.findElement(By.id("renew_nav")).click();
//		String actualTitle = driver.getTitle();
//		Set<String> allWid = driver.getWindowHandles();
//		for(String wid: allWid) {
//			if(actualTitle.contains("Renewal")) {
//			Thread.sleep(5000);
//			driver.switchTo().window(wid);
//			break;
//			}
//		}
		driver.findElement(By.id("policynumber")).sendKeys("123");
		driver.findElement(By.id("dob")).click();
	}
}