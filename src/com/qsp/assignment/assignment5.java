package com.qsp.assignment;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

// Q: WAST check whether the given option is present or not in Facebook month dropdown (use scanner class).
public class assignment5 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String inp = scan.nextLine();
		int count = 0;
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		WebElement month = driver.findElement(By.name("birthday_month"));
		Select s = new Select(month);
		List<WebElement> allOption = s.getOptions();
		for(WebElement ele: allOption) {
			String present = ele.getText();
			if(inp.equalsIgnoreCase(present)) {
				count++;
			}
		}
		if(count>0) {
			System.out.println("is present");
		}
		else {
			System.out.println("not present");
		}
		driver.quit();
	}
}