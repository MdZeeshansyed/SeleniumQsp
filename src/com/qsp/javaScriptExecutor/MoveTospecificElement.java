package com.qsp.javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MoveTospecificElement {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.netflix.com/in/");
//		WebElement ele = driver.findElement(By.xpath("//h2[text()='Frequently Asked Questions']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
	
//		js.executeScript("arguments[0].scrollIntoView(true)", ele);
		
								//or
		
		Point loc = driver.findElement(By.xpath("//h2[text()='Frequently Asked Questions']")).getLocation();
		int yAxis = loc.getY();
		js.executeScript("window.scrollTo(0," +yAxis+")");
	}
}
