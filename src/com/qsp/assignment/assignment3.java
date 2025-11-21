package com.qsp.assignment;

import org.openqa.selenium.By;
		import org.openqa.selenium.Dimension;
		import org.openqa.selenium.Keys;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

public class assignment3 {

	public static void main(String[] args) throws InterruptedException {
		
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.facebook.com");Thread.sleep(2000);
			
			WebElement emailTextbox=driver.findElement(By.xpath("//input[@placeholder=\"Email address or phone number\"]"));
			emailTextbox.sendKeys("abc");
			emailTextbox.sendKeys(Keys.CONTROL+"A");
			emailTextbox.sendKeys(Keys.CONTROL+"C");
			WebElement passwordTextbox=driver.findElement(By.xpath("//input[@placeholder=\"Password\"]"));
			passwordTextbox.sendKeys(Keys.CONTROL+"V");
			emailTextbox.clear();
			WebElement element=driver.findElement(By.xpath("//a[text()='Create new account']"));
			String tagName=element.getTagName();
			String tagtext=element.getText();
			String color=element.getCssValue("background-color");
			String link=element.getAttribute("href");
			System.out.println(tagName);
			System.out.println(tagtext);
			System.out.println(color);
			System.out.println(link);
			boolean result1=element.isDisplayed();
			if (result1==true) {
		        System.out.println("Login button is displayed");
				}
			else
				{
					System.out.println("Login button is not displayed");
				}
			boolean result2=element.isEnabled();
			if (result2==true) {
		        System.out.println("Login button is enabled");
				}
			else
				{
					System.out.println("Login button is not enabled");
				}
			element.click();
			WebElement RegistrationEmail=driver.findElement(By.name("reg_email__"));
			WebElement RegistrationPassword=driver.findElement(By.name("reg_passwd__"));
			Dimension d1=RegistrationEmail.getSize();
			int height=d1.getHeight();
			int width=d1.getWidth();
			int height2=RegistrationPassword.getRect().getHeight();
			int width2=RegistrationPassword.getRect().getWidth();
			if(height==height2&&width==width2) {
				System.out.println("Both textboxes having same height and width");
			}
			else
			{
				System.out.println("Both textboxes are not having same height and width");
			}
			
			WebElement FemaleRadioButton=driver.findElement(By.xpath("//label[text()='Female']/..//input[@id=\"sex\"]"));
			WebElement MaleRadioButton =driver.findElement(By.xpath("//label[text()='Male']/..//input[@id=\"sex\"]"));
			WebElement CustomButton =driver.findElement(By.xpath("//label[text()='Custom']/..//input[@id=\"sex\"]"));
			
			int Yaxis1=FemaleRadioButton.getLocation().getY();
			int Yaxis2=MaleRadioButton.getLocation().getY();
			int Yaxis3=CustomButton.getLocation().getY();
			
			if(Yaxis1==Yaxis2&&Yaxis2==Yaxis3) {
				System.out.println("All radio buttons are aligned properly");
			}
			else
			{
				System.out.println("All radio buttons are not aligned properly");
			}		

			MaleRadioButton.click();
			boolean result3=MaleRadioButton.isSelected();
			if (result3==true) {
		        System.out.println("Male radio button is selected");
				}
			else
				{
					System.out.println("Male radio button is not selected");
				}

			WebElement element6=driver.findElement(By.xpath("//button[@name=\"websubmit\"]/..//button[text()='Sign Up']"));
			element6.submit();
			
			driver.quit();
			
	}
}