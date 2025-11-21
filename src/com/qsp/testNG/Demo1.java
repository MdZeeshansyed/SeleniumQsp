package com.qsp.testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo1 {
	@Test
	public void demo1(){
		Reporter.log("Hello World", true); //It will print in both report and console
	}
	@Test
	public void learnSel() {
		Reporter.log("selenium"); //It will print only in the report
	}
	@Test
	public void java() {
		System.out.println("java"); //It will print only in the console
	}
}