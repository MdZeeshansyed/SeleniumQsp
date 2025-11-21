package com.qsp.assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

	public class assignment4 {
			public static void main(String[] args) {
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("http://www.flipkart.com");
			WebElement	ele=driver.findElement(By.name("q"));
			ele.sendKeys("iphone 14 pro max");
			ele.sendKeys(Keys.ENTER);
			
		   List<WebElement>  mobileName=driver.findElements(By.xpath("//div[contains(text(),'Apple iPhone 14 Pro Max')]"));
		   
		   
		   int count=mobileName.size();
		   for(WebElement mobileNameIteration : mobileName) {
		   	
			   for (int i = 0; i < mobileName.size(); i++) {
		           String name = mobileName.get(i).getText();
		           System.out.println(name );
		       }

		    	System.out.println(mobileNameIteration);
		   }
		   
		   
		   driver.quit();
			
	}
}