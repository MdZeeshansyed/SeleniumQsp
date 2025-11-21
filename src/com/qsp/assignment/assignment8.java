package com.qsp.assignment;

import java.time.Duration;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assignment8 {

	public static void main(String[] args) throws InterruptedException {
		Scanner s = new Scanner(System.in);
		String title = s.next();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://secure.indeed.com");
		driver.findElement(By.id("login-google-button")).click();
		driver.findElement(By.id("apple-signin-button")).click();
		Thread.sleep(2000);
		Set<String> allWid = driver.getWindowHandles();
		for(String wid: allWid) {
			Thread.sleep(2000);
			driver.switchTo().window(wid);
			String actualTitle = driver.getTitle();
			if(driver.getTitle().contains(title)) {
//			driver.close(); //it will close specific window
				break;
			}
		}
	}

}
