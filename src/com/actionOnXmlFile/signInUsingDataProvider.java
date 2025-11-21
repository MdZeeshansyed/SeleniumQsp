package com.actionOnXmlFile;

import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;

import javax.swing.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.qsp.assignment.assign;

public class signInUsingDataProvider {
WebDriver driver;
	
	@BeforeTest
	
	void Open_Browser() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}
	
	@Test(priority = 1)
	
	void Click_SignIn() {
		WebElement we1 = driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		Actions actions = new Actions(driver) {
		actions.moveToElement(we1).build().perform();
	
		
		
		WebElement we2 = driver.findElement(By.xpath("//*[@id=\"nav-link-accountList-nav-line-1\"]"));
		actions.moveToElement(we2);
		actions.click().build().perform();
	}
	
	@Test(priority = 2)
	
	void fill_details() throws InterruptedException {
		
		WebElement enter_email = driver.findElement(By.xpath("//*[@id='ap_email_login']"));
		Thread.sleep(2000);
		enter_email.sendKeys("syedzeeshanszxy@gmail.com");
		WebElement click = driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input"));
		click.click();
		Thread.sleep(2000);
		WebElement enter_password = driver.findElement(By.id("ap_password"));
		enter_password.sendKeys("zeeshan@1234");
		WebElement submit = driver.findElement(By.id("signInSubmit"));
		submit.click();
	}
	
	@Test(priority = 3)
	
	void add_to_cart()
	{
		WebElement search_pro = driver.findElement(By.id("twotabsearchtextbox"));
		search_pro.sendKeys("redmi mobile");
		
		WebElement click = driver.findElement(By.id("nav-search-submit-button"));
		click.click();
		
//		WebElement add = driver.findElement(By.id("a-autoid-1-announce"));
//		add.click();
		
		WebElement price_range_1 = driver.findElement(By.xpath("//*[@id=\"p_36/range-slider_slider-item_upper-bound-slider\"]"));
//		Actions a = new Actions(driver);
//		a.dragAndDropBy(price_range_1, 1100, 1700);
		price_range_1.sendKeys(Keys.ARROW_LEFT);
		driver.findElement(By.xpath("//input[@class='a-button-input']")).click();
	}
	
	@AfterTest
	void Close() throws InterruptedException {
		
		Thread.sleep(10000);
		driver.close();
	}

}

}
