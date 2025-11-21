package com.actiTime.testScript;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.actiTime.Generic_annotation.BaseClass;

public class customerModule extends BaseClass{
	@Test(groups = "SmokeTest")
	void createCustomer() throws InterruptedException {
		Reporter.log("createCustomer", true);
	}
	
	@Test(groups = "RegressionTest")
	void deleteCustomer() {
		Reporter.log("deleteCustomer", true);
	}
	
	@Test(groups = "RegressionTest")
	void modifyCustomer() {
		Reporter.log("modifyCustomer", true);
	}
}