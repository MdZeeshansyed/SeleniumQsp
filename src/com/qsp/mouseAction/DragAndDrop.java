package com.qsp.mouseAction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demo.automationtesting.in/Alerts.html");
		Actions a = new Actions(driver);
		WebElement ele1 = driver.findElement(By.linkText("Interactions"));
		a.moveToElement(ele1).perform(); Thread.sleep(2000);
		WebElement ele2 = driver.findElement(By.linkText("Drag and Drop"));
		a.moveToElement(ele2).perform(); Thread.sleep(2000);
		WebElement ele3 = driver.findElement(By.linkText("Static"));
		a.moveToElement(ele3).perform();
		a.click(ele3).perform(); Thread.sleep(2000);
		WebElement selenium = driver.findElement(By.id("node"));
		WebElement angular = driver.findElement(By.id("angular"));
		WebElement droparea = driver.findElement(By.id("droparea"));
		WebElement mongo = driver.findElement(By.id("mongo"));
		// Drag and Drop selenium element
		a.dragAndDrop(selenium, droparea).perform();
		//click and hold angular element, move and relelase Note: Without using dragAndDrop method
		a.clickAndHold(angular).moveToElement(droparea).release().perform();
		a.dragAndDrop(mongo, droparea).perform();
	}

}
