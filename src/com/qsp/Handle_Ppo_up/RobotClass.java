package com.qsp.Handle_Ppo_up;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RobotClass {

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/");
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_META);
		r.keyPress(KeyEvent.VK_P);
		r.keyRelease(KeyEvent.VK_META);
		r.keyPress(KeyEvent.VK_ENTER);Thread.sleep(5000);
		driver.quit();
		
	}

}
