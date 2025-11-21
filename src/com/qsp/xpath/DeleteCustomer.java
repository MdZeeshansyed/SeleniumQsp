package com.qsp.xpath;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DeleteCustomer {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://online.actitime.com/szeeshan/timetrack/enter.do");
		driver.findElement(By.id("username")).sendKeys("syedzeeshanszxy@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("gHHNut4X");
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		driver.findElement(By.linkText("Tasks")).click();
		
		//
		
		
		driver.findElement(By.xpath("//input[@placeholder='Quick search by name ...']")).sendKeys("hella");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[@class='highlightToken']/../../../div[@class='editButton']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(@class,'edit_customer_sliding_panel')]//div[text()='ACTIONS']")).click();
        driver.findElement(By.xpath("//div[contains(@class,'edit_customer_sliding_panel')]//div[text()='Delete']")).click();
        driver.findElement(By.xpath("//span[text()='Delete permanently']")).click();
        driver.findElement(By.id("logoutLink")).click();
        driver.quit();
	}
}