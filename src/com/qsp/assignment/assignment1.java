package com.qsp.assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class assignment1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		WebDriver1.launch(driver);
		
		WebDriver driver1 = new FirefoxDriver();
		WebDriver1.launch(driver1);
	}
}
