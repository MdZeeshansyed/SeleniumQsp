package com.qsp.Handle_DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Reading_whole_columnIn_Excel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./Data/OrangeHRM_TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		short lastCol = wb.getSheet("Sheet1").getRow(0).getLastCellNum();
		System.out.println(lastCol);
		for(int i=0; i<lastCol; i++) {
			String data = wb.getSheet("Sheet1").getRow(0).getCell(i).getStringCellValue();
			System.out.println(data);
		}
	}
}