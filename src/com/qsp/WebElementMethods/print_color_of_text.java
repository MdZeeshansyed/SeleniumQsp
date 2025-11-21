package com.qsp.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class print_color_of_text {

	public static void main(String[] args) throws InterruptedException {
	
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://www.fb.com");
		        driver.findElement(By.xpath("//button[@name='login']")).click();
		        Thread.sleep(2000); 

		        
		        WebElement errorElement = driver.findElement(By.xpath("//a[normalize-space()='Find your account and log in.']"));
		        String errorColor = errorElement.getCssValue("color");
		    

		    
		        WebElement kannadaLink = driver.findElement(By.xpath("//a[@title='Kannada']"));
		        String tooltipText = kannadaLink.getAttribute("title");
		        System.out.println("Tooltip text: " + tooltipText);

		        String tooltipColor = kannadaLink.getCssValue("color");
		        System.out.println("Tooltip text color: " + tooltipColor);

		        driver.quit();
	}
}