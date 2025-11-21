package com.qsp.assignment;

import org.openqa.selenium.Point;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

public class WebDriver1 {

	public static void launch(WebDriver driver) throws InterruptedException {
		driver.get("https://www.instagram.com");
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.twitter.com");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().back();
		driver.navigate().refresh();
		
		driver.manage().deleteAllCookies();
		
		String expected_url = "https://www.instagram.com/";
		String expected_title = "instagram";
		
		String actual_url = driver.getCurrentUrl();
		String actual_title = driver.getTitle();
		
		Thread.sleep(2000);
		
		if(actual_title.equalsIgnoreCase(expected_title) && actual_url.equals(expected_url))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
		Thread.sleep(2000);
		
		Dimension dim = new Dimension(1080, 720);
		driver.manage().window().setSize(dim);
		
		Thread.sleep(2000);
		
		Point p = new Point(333, 456);
		driver.manage().window().setPosition(p);
		
		Thread.sleep(2000);
		
		driver.manage().window().minimize();
		driver.quit();	
	}
}