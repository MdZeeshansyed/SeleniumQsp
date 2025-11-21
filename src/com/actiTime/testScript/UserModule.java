package com.actiTime.testScript;

import org.testng.Reporter;
import org.testng.annotations.Test;

import com.actiTime.Generic_annotation.BaseClass;

public class UserModule extends BaseClass{
	@Test(groups = "SmokeTest")
	void createProject() {
		Reporter.log("createUser", true);
	}
	
	@Test(groups = "RegressionTest")
	void deleteProject() {
		Reporter.log("deleteUser", true);
	}
	
	@Test(groups = "RegressionTest")
	void modifyProject() {
		Reporter.log("modifyUser", true);
	}
}