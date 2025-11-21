package com.qsp.mouseAction;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action1 {

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://online.actitime.com/tyss/login.do");
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.name("pwd")).sendKeys("manager"+Keys.ENTER);
		//driver.findElement(By.xpath("//div[text()='Login ']")).click();
		driver.findElement(By.xpath("//div[contains(@class,'button_support')]")).click();
		driver.findElement(By.xpath("//a[text()='About your actiTIME']")).click();
		Thread.sleep(2000);
		WebElement link = driver.findElement(By.linkText("Read Service Agreement"));
		Thread.sleep(2000);
		Actions a = new Actions(driver);
		a.contextClick(link).perform();
		Thread.sleep(2000);
		Robot r = new Robot();
		Thread.sleep(2000);
		r.keyPress(KeyEvent.VK_O);
		r.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
		driver.quit();
	}
}
