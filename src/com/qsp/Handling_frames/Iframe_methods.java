package com.qsp.Handling_frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe_methods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("file:///C:/Users/ADMIN/Desktop/T1.html");

        driver.findElement(By.id("un")).sendKeys("Donald Trump");
        driver.switchTo().frame(0);
        driver.findElement(By.id("email")).sendKeys("Trump@US");
        driver.switchTo().parentFrame();
        driver.findElement(By.id("pwd")).sendKeys("Tariff");
        driver.switchTo().frame("SingleFrame");
        driver.findElement(By.id("contact")).sendKeys("9876543210");
        driver.quit();
	}

}
