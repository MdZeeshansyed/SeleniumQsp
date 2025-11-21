package com.qsp.assignment2;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions; 

public class iframe {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.hdfcbank.com/");
		Actions a = new Actions(driver);
		WebElement ele1 = driver.findElement(By.xpath("//button[@ng-if='mainctrl.loginmenuClosed']"));
		a.moveToElement(ele1);
		driver.findElement(By.xpath("//a[@href='https://netbanking.hdfcbank.com/netbanking/']")).click();
		Thread.sleep(3000);
		Set<String> winAdd = driver.getWindowHandles();
		for(String ele: winAdd) {
			System.out.println(ele);
			driver.switchTo().window(ele);
			String title = driver.getTitle();
			System.out.println(title);
		}
		
	}
}