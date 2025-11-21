package com.qsp.Handle_DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_excel_file {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./Data/testScript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Cell data = wb.getSheet("Sheet1").getRow(1).getCell(1);
		System.out.println(data);
		WebDriver driver = new ChromeDriver();
		
	}

}
