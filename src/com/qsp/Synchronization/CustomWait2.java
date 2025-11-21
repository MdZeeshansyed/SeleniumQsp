package com.qsp.Synchronization;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomWait2 {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		
				d.manage().window().maximize();
				d.get("https://online.actitime.com/tyss/login.do");
				d.findElement(By.id("username")).sendKeys("admin");
				d.findElement(By.name("pwd")).sendKeys("manager");
				d.findElement(By.xpath("//div[text()='Login ']")).click();
				
				for(int i=0;i<1000;i++) {
					try {
						d.findElement(By.id("logutLink")).click();
						break;
					}
					catch( NoSuchElementException  e) {
						System.out.println(i);
					}
				}
		d.quit();
	}
}