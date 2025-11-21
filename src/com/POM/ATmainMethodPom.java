package com.POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ATmainMethodPom {

	@Test
	public void demo() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://online.actitime.com/szeeshan/timetrack/enter.do");
		ActiTimePom ap = new ActiTimePom(driver);
		ap.login("zee12344556", "1234567");
		Thread.sleep(2000);
		ap.login("syedzeeshanszxy@gmail.com", "gHHNut4X");
	}

}
