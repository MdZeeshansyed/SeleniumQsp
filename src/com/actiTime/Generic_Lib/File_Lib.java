package com.actiTime.Generic_Lib;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * It is a generic class where we have generic methods to read data from property file
 * and read and write data into excel file
 */

public class File_Lib {
	
	/**
	 * It is a generic method to fetch the data from property file
	 * @param key
	 * @return the value based on the mentioned key name
	 * @throws IOException
	 */
	public String readPropertyData(String key) throws IOException {
		FileInputStream fis = new FileInputStream("./Data/commondata.properties");
		Properties p = new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;
	}
	
	/**
	 * It is a generic method to read data from excel file
	 * @param sheetName @param row @param cell
	 * @return the String data present in the mentioned sheetName, row index and cell index
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String readExcelData(String sheetName, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./Data/OrangeHrm_TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(row).getCell(cell).getStringCellValue();
		return data;
	}
	
	/**
	 * It is generic method to write data into excel file based on the mentioned value to the
	 * respective sheet, row, cell
	 * @param sheetName
	 * @param row
	 * @param cell
	 * @param value
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public void writeDataIntoExcel(String sheetName, int row, int cell, String value) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./Data/OrangeHrm_TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(sheetName).getRow(row).getCell(cell).setCellValue(value);
		FileOutputStream fos = new FileOutputStream("./Data/OrangeHrm_TestData.xlsx");
		wb.write(fos);
		wb.close();
	}
}
