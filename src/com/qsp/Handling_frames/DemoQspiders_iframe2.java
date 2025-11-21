package com.qsp.Handling_frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoQspiders_iframe2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/");Thread.sleep(2000);
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();Thread.sleep(5000);
		driver.findElement(By.xpath("//*[text()='Frames']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//*[text()='iframes']")).click();
		driver.findElement(By.linkText("Nested with Multiple iframe")).click();
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		String email=driver.findElement(By.xpath("//p[text()='Default Email']/following-sibling::p")).getText();
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys(email);
		driver.switchTo().parentFrame();
		driver.switchTo().parentFrame();
		String pwd=driver.findElement(By.xpath("//p[text()='Default Password']/following-sibling::p")).getText();
        driver.switchTo().frame(0);
        driver.switchTo().frame(1);
        driver.findElement(By.id("password")).sendKeys(pwd);
        driver.switchTo().defaultContent();
        driver.switchTo().frame(0);
        String cnfpwd=driver.findElement(By.xpath("//p[contains(text(),'Confirm Password')]/following-sibling::p")).getText();
        driver.switchTo().frame(0);
        driver.switchTo().frame(2);
        driver.findElement(By.id("confirm")).sendKeys(cnfpwd);
        driver.switchTo().parentFrame();
        driver.switchTo().frame(3);
        driver.findElement(By.id("submitButton")).click();
        driver.quit();
	}
}