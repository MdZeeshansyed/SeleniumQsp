package com.qsp.assignment2;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AlertPopupWithTextbox {
	
public static void main(String[] args) {
//		ChromeOptions opt = new ChromeOptions();
//		opt.addArguments("--headless");
//		WebDriver driver = new ChromeDriver(opt);
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.get("https://demo.automationtesting.in/Alerts.html");	
//		driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
//		driver.findElement(By.xpath("//button[text()='click the button to demonstrate the prompt box ']")).click();
//		Alert txtBox = driver.switchTo().alert();
//		txtBox.sendKeys("Nadiya Jii");
//		txtBox.accept();
//		String greetingtxt = driver.findElement(By.id("demo1")).getText();
//		System.out.println(greetingtxt);
//		driver.quit();
		
		WebDriver d = new ChromeDriver();
		d.get("https://demoapps.qspiders.com/ui/captcha?sublist=0");
		d.findElement(By.xpath("//div[@class='recaptcha-checkbox-border']")).click();
		Actions a = new Actions(d);
		
				
	}
}