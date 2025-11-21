package com.qsp.Handling_frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class YouTube_Music_on_Google_page {

	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
		driver.switchTo().frame("app");
		WebElement YM_ele = driver.findElement(By.xpath("//span[text()='YouTube Music']"));
		Actions a = new Actions(driver);
		a.scrollToElement(YM_ele).click();
		Thread.sleep(2000);
		driver.quit();
	}

}
