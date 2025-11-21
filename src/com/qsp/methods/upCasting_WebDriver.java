package com.qsp.methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class upCasting_WebDriver {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		A_WebDriver.test(driver);
		
		WebDriver driver2 = new FirefoxDriver();
		A_WebDriver.test(driver2);

	}
}