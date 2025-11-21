package com.qsp.methods;

import org.openqa.selenium.WebDriver;

public class A_WebDriver {
	public static void test(WebDriver driver) {
		driver.get("https://google.com");
		String title =  driver.getTitle();
		System.out.println(title);
		driver.close();	
	}
}