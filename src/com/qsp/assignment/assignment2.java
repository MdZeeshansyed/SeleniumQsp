package com.qsp.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class assignment2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		boolean res = driver.findElement(By.xpath("//img[@alt='Cart']")).isDisplayed();
		if(res==true) {
			System.out.println("Cart button is displayed");
		}
		else {
			System.out.println("Cart button is not displayed");
		}
		
		driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		
		String missing_item = driver.findElement(By.xpath("//div[text()='Missing Cart items?']")).getText();
		System.out.println(missing_item);
		
		WebElement find=driver.findElement(By.xpath("//div[text()='Missing Cart items?']"));
		System.out.println(find);
		driver.quit();
	}
}