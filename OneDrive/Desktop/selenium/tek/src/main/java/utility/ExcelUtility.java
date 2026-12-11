package utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
public String getDataFromExcelFile(String SheetName, int rowNum, int cellNum) throws IOException {
		
		FileInputStream fis=new FileInputStream("./src/test/resources/ExcelFile/Book1.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String data = wb.getSheet(SheetName).getRow(rowNum).getCell(cellNum).toString();
		return data;
	}
	
	public int getRowCount(String SheetName) throws IOException {
	
		FileInputStream fis=new FileInputStream("./src/test/resources/ExcelFile/Book1.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(SheetName).getLastRowNum() ;
		
		return rowCount;
	}
	
	public void setDataIntoExcel(String SheetName, int row, int cell, String data) throws IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/ExcelFile/Book1.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		wb.getSheet(SheetName).getRow(row).getCell(cell).toString();
		
		FileOutputStream fos=new FileOutputStream("./src/test/resources/ExcelFile/Book1.xlsx");
		wb.write(fos);
		wb.close();
		
	}

	
	
}
