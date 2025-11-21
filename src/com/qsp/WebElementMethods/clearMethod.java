package com.qsp.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class clearMethod {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.opensourcebilling.org/en/users/sign_in");
	driver.findElement(By.xpath("//label[@for='filled-in-box']")).click();
//	driver.findElement(By.xpath("//input[@id='email']")).clear();
//	driver.findElement(By.xpath("//input[@id='password']")).clear();
	driver.findElement(By.id("email")).clear();
	driver.findElement(By.id("password")).clear();
	Thread.sleep(2000);
	driver.quit();
	}
}