package com.qsp.assignment;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindTheElement_withoutUsingFindelement {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.google.com/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement elById = (WebElement) js.executeScript("return document.getElementById(arguments[0]);", "myId");
	}
}