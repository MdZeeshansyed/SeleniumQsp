package com.qsp.xpath;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActitimeCreateUser {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://online.actitime.com/szeeshan/timetrack/enter.do");
		driver.findElement(By.id("username")).sendKeys("syedzeeshanszxy@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("gHHNut4X");
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		driver.findElement(By.xpath("//div[text()='Users']")).click();
		driver.findElement(By.xpath("//div[text()='New User']")).click();
		Thread.sleep(5000);
		//driver.switchTo().frame("Add User");
		driver.findElement(By.id("(createUserPanel_firstNameField")).sendKeys("Tandoori");
		driver.findElement(By.id("createUserPanel_lastNameField")).sendKeys("Murgi");
		driver.findElement(By.id("createUserPanel_emailField")).sendKeys("zaikatandoori@gmail.com");
		//driver.findElement(By.name("firstName")).sendKeys("Sweety");
		//driver.findElement(By.name("lastName")).sendKeys("G");
		//driver.findElement(By.name("email")).sendKeys("sweety@gmail.com");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//div[contains(@class,'button') and text()='Save & Send Invitation']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Close']")).click();
		driver.findElement(By.xpath("//span[text()='G, Sweety']")).click();
		Thread.sleep(2000);
		driver.findElement(By.className("actions")).click(); 
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		driver.findElement(By.id("logoutLink")).click();
		Thread.sleep(2000);
		driver.quit();
	}
}