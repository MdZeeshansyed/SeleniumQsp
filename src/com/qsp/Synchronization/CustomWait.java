package com.qsp.Synchronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomWait {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://online.actitime.com/tyss/login.do");
		d.findElement(By.id("username")).sendKeys("admin");
		d.findElement(By.name("pwd")).sendKeys("manager");
		d.findElement(By.xpath("//div[text()='Login ']")).click();
		for(int i =0; i<=5000; i++) {
			String title = d.getTitle();
			if(title.equals("actiTIME -  Enter Time-Track")) {
				System.out.println(title);
				break;
			}
		}
		System.out.println("out of loop");
		d.quit();
	}

}
