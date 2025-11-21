package com.qsp.methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Validate_using_getTitle_getCurrentUrl {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String expectedTitle = "instagram";
		String expectedUrl = "https://www.instagram.com/";
		driver.get("https://instagram.com");
		String actualTitle = driver.getTitle();
		String actualUrl = driver.getCurrentUrl();
		
		if(actualTitle.equalsIgnoreCase(expectedTitle) && actualUrl.equals(expectedUrl))
		{
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		driver.quit();
	}
}