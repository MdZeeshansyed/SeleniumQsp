package com.qsp.xpath;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateCustomer {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://online.actitime.com/ggayathri/login.do");
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.name("pwd")).sendKeys("manager");
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		driver.findElement(By.linkText("Tasks")).click();
		driver.findElement(By.className("addNewButton")).click();
		driver.findElement(By.xpath("//div[text()='New Customer']")).click();
		driver.findElement(By.xpath("//input[contains(@class,'inputFieldWithPlaceholder newNameField')]")).sendKeys("SBI-03");
		driver.findElement(By.xpath("//textarea[@placeholder='Enter Customer Description']")).sendKeys("Banking");
		driver.findElement(By.xpath("//div[text()='- Select Customer -']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[text()='Our company'])[last()]")).click();
		driver.findElement(By.xpath("//div[text()='Create Customer']")).click();
		driver.findElement(By.id("logoutLink")).click();
		driver.quit();
	}

}
