package com.qsp.Handle_Ppo_up;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class child_window {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://secure.indeed.com");
		driver.findElement(By.id("login-google-button")).click();
		driver.findElement(By.id("apple-signin-button")).click();
		Thread.sleep(2000);
		Set<String> allWid = driver.getWindowHandles();
		for(String wid: allWid) {
			Thread.sleep(2000);
			driver.switchTo().window(wid);
			System.out.println(driver.getTitle());
			driver.close();
		}
	}
}