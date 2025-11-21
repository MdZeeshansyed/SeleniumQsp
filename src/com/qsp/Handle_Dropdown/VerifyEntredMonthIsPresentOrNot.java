package com.qsp.Handle_Dropdown;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class VerifyEntredMonthIsPresentOrNot {

	public static void main(String[] args) {
		System.out.println("Enter a month: ");
		Scanner sc=new Scanner(System.in);
		String str = sc.next();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.facebook.com/r.php/");
		
		WebElement sel = driver.findElement(By.xpath("//select[@title='Month']"));
		Select s=new Select(sel);
		List<WebElement> allOpt = s.getOptions();
		int count=0;
		for(int i=0;i<allOpt.size();i++)
		{
			 WebElement add = allOpt.get(i);
			 String val=add.getText();
			 if(str.equalsIgnoreCase(val))
				 count++;
			}
		if(count==1)
			System.out.println(str+" month is found in dropdown");
		else
			System.out.println(str+" month is not found");
		driver.quit();
	}

}
