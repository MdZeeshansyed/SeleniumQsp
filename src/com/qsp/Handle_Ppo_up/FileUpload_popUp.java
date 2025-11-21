package com.qsp.Handle_Ppo_up;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FileUpload_popUp {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		driver.findElement(By.id("my-text-id")).sendKeys("Zeeshan");
		driver.findElement(By.name("my-password")).sendKeys("12345");
		driver.findElement(By.name("my-textarea")).sendKeys("hello world");
		
		WebElement we = driver.findElement(By.name("my-select"));
		Select select = new Select(we);
		select.selectByIndex(2);
		Thread.sleep(1500);
	
		
		driver.findElement(By.name("my-datalist")).sendKeys("New York");
		
	
		File f = new File("./Data/Java class notes.rtf");
		String absPath = f.getAbsolutePath();
		driver.findElement(By.name("my-file")).sendKeys(absPath);
		Thread.sleep(1500);

		
		driver.findElement(By.name("my-check")).click();
		driver.findElement(By.name("my-check")).click();
		Thread.sleep(1500);
		driver.findElement(By.id("my-check-2")).click();
		Thread.sleep(1500);
		
		driver.findElement(By.id("my-radio-2")).click();
		Thread.sleep(2500);
		driver.quit();
		
		
	}

}
