package com.qsp.Handle_DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Reading_whole_rowIn_Excel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./Data/testScript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet("InvalidSheet").getLastRowNum();
		int LastRow = wb.getSheet("InvalidSheet").getLastRowNum();
		for(int i =0; i<=LastRow;i++) { //in order to iterate rows in the sheet
			short lastCell = wb.getSheet("InvalidSheet").getRow(i).getLastCellNum();
			for(int j =0; j<lastCell; j++) { //In order to iterate cells in a row
				String data = wb.getSheet("InvalidSheet").getRow(i).getCell(j).getStringCellValue();
				System.out.println(data + " ");
			}
			System.out.println();
		}
	}
}