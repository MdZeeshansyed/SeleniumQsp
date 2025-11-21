package com.qsp.assignment2;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class ChildWindowDropdown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://careinsurance.com");
		driver.findElement(By.id("renew_nav")).click();
		Set<String> allWin = driver.getWindowHandles();
		for(String ele: allWin) {
			System.out.println(ele);
			driver.switchTo().window(ele);
			String title = driver.getTitle();
			System.out.println(title);
		}
		driver.findElement(By.id("policynumber")).sendKeys("123");
		driver.findElement(By.id("dob")).click();
		WebElement mon = driver.findElement(By.xpath("//select[@data-handler='selectMonth']"));
		Select s = new Select(mon);
		s.selectByIndex(11);
		WebElement year = driver.findElement(By.xpath("//select[@aria-label='Select year']"));
		Select s1 = new Select(year);
		s1.selectByValue("2000");
//		WebElement day = driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']"));
//		Select s2 = new Select(day);
//		s2.selectByIndex(17);
		driver.findElement(By.xpath("//a[text()='18']")).click();
		driver.findElement(By.id("alternative_number")).sendKeys("1234567890");
		driver.findElement(By.id("renew_policy_submit")).click();
		
		
	}
}