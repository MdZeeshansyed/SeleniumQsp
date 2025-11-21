package com.actionOnXmlFile;

import org.testng.annotations.DataProvider;

public class DataProviderClass {
	DataDrivenTestingUsingXML d = new DataDrivenTestingUsingXML();
//	s.fill_details();
	
	@DataProvider(name = "dp")
	Object[][] loginData()
	{
	
	Object data[][] = {
			{"abc@gmail.com", "test123"},
			{"xyz@gmail.comm", "zeeshan@1234"},
			{"syedzeeshanszxy@gmail.com", "zeeshan"},
			{"syedzeeshanszxy@gmail.com", "zeeshan@1234"},
		};
	return data;
	}	
}
