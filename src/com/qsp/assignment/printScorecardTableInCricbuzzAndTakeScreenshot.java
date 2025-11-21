package com.qsp.assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class printScorecardTableInCricbuzzAndTakeScreenshot {
	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://google.com");
		driver.findElement(By.id("APjFqb")).sendKeys("rcb 49 all out scorecard");
		driver.findElement(By.xpath("Kolkata Knight Riders vs Royal Challengers Bangalore ...")).click();
		driver.findElement(By.xpath("//a[@title='Kolkata Knight Riders vs Royal Challengers Bangalore, 27th Match Scorecard']")).click();
		Thread.sleep(2000);
		driver.quit();
	}
}
