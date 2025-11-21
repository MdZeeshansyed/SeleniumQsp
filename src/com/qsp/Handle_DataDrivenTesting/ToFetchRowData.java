package com.qsp.Handle_DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToFetchRowData {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./Data/OrangeHRM_TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int lastRow = wb.getSheet("Sheet1").getLastRowNum();
		System.out.println(lastRow);
		for(int i = 0; i<=lastRow;i++) {
			String data = wb.getSheet("Sheet1").getRow(i).getCell(0).getStringCellValue();
			System.out.println(data);
		}
	}
}