package com.qsp.assignment;

import java.time.Duration;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//	Open browser and trigger demoapps.qspiders.com
//	Click on UI testing concepts —> pop-ups —> browser windows —> multiple windows —> shop now button
//	Move the control to entered window --> add the item to cart --> click on add to cart

public class assignment9 {

	public static void main(String[] args) throws InterruptedException {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the title");
		String title = sc.next();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		driver.findElement(By.xpath("//a[text()='Multiple Windows']")).click();
		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
		Set<String> allwid = driver.getWindowHandles();
		for (String all : allwid) {
			driver.switchTo().window(all);
			String actualwindow = driver.getTitle();
			if (actualwindow.contains(title)) {
				break;
			}
		}
		System.out.println(driver.getTitle());
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		driver.findElement(By.tagName("svg")).click();
		WebElement a = driver.findElement(By.xpath("//h3[text()='High-Performance Laptop']"));
		String b = a.getText();
		System.out.println(b);
		driver.quit();
	}
}
