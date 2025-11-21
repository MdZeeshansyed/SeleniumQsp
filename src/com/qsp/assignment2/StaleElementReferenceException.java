package com.qsp.assignment2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementReferenceException {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Others']")).click();
		driver.findElement(By.xpath("//section[text()='Stale Element']")).click();
		WebElement enterText = driver.findElement(By.xpath("//a[text()='Click here to enter some text']"));
		enterText.click();
//		Here it will cause the exception cuz we are using the ref variable twice
		enterText.sendKeys("hella");
	}
}