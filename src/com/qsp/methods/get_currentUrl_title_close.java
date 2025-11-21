package com.qsp.methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_currentUrl_title_close {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://instagram.com");
		
		String title = driver.getTitle();
		System.out.println(title);
		
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		driver.close();
	}
}