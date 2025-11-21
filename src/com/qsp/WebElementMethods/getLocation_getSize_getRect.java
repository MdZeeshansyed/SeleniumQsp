package com.qsp.WebElementMethods;

import java.awt.Rectangle;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getLocation_getSize_getRect {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com");
        driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/form[1]/div[5]/a[1]")).click();
        WebElement fn = driver.findElement(By.name("firstname"));
        WebElement LN = driver.findElement(By.name("lastname"));
        Dimension d = fn.getSize();
        Dimension d1 = LN.getSize();
        
        
        int h1 = d.getHeight();
        int w1 = d.getWidth();
        int h2 = d1.getHeight();
        int w2 = d1.getWidth();
        
        if(d1==d) {
        	System.out.println("Both are of same size");
        }
        else {
        	System.out.println("Size are differ");
        }
        
        Point p1 = fn.getLocation();
        Point p2 = LN.getLocation();
        
        int x1 = p1.getY();
        int x2 = p2.getY();
        
        if(x1==x2) {
        	System.out.println("Aligned");
        }
        else {
        	System.out.println("not aligned");
        }
        Thread.sleep(2000); 
        driver.quit();
        
        int rh1 = fn.getRect().getHeight();
        int rw1 = fn.getRect().getWidth();
        int rx1 = fn.getRect().getX();
        int ry1 = fn.getRect().getY();
        
        
	}
}
