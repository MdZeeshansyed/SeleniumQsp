package com.actiTime.testScript;

import org.testng.Reporter;
import org.testng.annotations.Test;

import com.actiTime.Generic_annotation.BaseClass;

public class ProjectModule extends BaseClass{
	@Test(groups = "SmokeTest")
	void createProject() {
		Reporter.log("createProject", true);
	}
	
	@Test(groups = "RegressionTest")
	void deleteProject() {
		Reporter.log("deleteProject", true);
	}
	
	@Test(groups = "RegressionTest")
	void modifyProject() {
		Reporter.log("modifyProject", true);
	}
}
