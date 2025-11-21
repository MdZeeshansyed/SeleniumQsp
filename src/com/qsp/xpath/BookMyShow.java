package com.qsp.xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BookMyShow {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d = new ChromeDriver();
		d.get("https://in.bookmyshow.com/explore/home/bengaluru");
		d.manage().window().maximize();
		Thread.sleep(2000);
		d.findElement(By.xpath("//div[text()='Movies Now Showing in Bengaluru']/..//a")).click();
	}
}