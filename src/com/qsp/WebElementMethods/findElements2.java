package com.qsp.WebElementMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElements2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.findElement(By.name("q")).sendKeys("Qspiders");
		Thread.sleep(5000);
		List<WebElement> allsuggestion = driver.findElements(By.xpath("//span[contains(text(),'qspiders')]"));
		int count= allsuggestion.size();
		System.out.println(count);
		for(WebElement ele: allsuggestion) {
			String text = ele.getText();
			System.out.println(text);
		}
		driver.quit();

	}

}
