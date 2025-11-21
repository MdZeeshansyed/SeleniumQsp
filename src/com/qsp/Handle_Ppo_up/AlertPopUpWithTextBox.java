package com.qsp.Handle_Ppo_up;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopUpWithTextBox {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
		driver.findElement(By.xpath("//button[text()='click the button to demonstrate the prompt box ']")).click();
		Alert alert=driver.switchTo().alert();
		alert.sendKeys("Qspider!");
		Thread.sleep(2000);
		alert.accept();
		String text = driver.findElement(By.id("demo1")).getText();
		System.out.println("The returned text is: "+text);
		driver.quit();
	}

}
