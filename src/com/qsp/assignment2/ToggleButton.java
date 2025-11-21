package com.qsp.assignment2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToggleButton {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/toggle?sublist=0");
		WebElement tog = driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[2]/section[1]/main[1]/section[1]/article[1]/aside[1]/div[1]/aside[1]/div[1]/div[2]/section[1]/aside[1]/article[2]/label[1]/span[1]/span[1]"));
		tog.click();	
		}
}