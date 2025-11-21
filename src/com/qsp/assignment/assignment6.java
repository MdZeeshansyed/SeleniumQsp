package com.qsp.assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

//Q: WAST select last option in the dropdown. (Size-1).

public class assignment6 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		WebElement month = driver.findElement(By.name("birthday_month"));
		Select s = new Select(month);
		List<WebElement> allOption = s.getOptions();
		int size = allOption.size();
		System.out.println(size);
		s.selectByIndex(size-1);
		Thread.sleep(2000);
		driver.close();
		
		
	}
}