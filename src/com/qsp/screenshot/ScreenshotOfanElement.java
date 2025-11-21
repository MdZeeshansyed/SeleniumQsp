package com.qsp.screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotOfanElement {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.fcbarcelona.com/en/");
		WebElement img = driver.findElement(By.xpath(null));
		File src = img.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshot/fcb.png");
		FileUtils.copyFile(src, dest);
		Thread.sleep(4000);
		driver.quit();
	}
}