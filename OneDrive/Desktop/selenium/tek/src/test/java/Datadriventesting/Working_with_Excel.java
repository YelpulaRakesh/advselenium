package Datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

   public class Working_with_Excel {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub

		//Step1:-get the excel path location & java object of the physical excelfile
		FileInputStream fis=new FileInputStream("C:\\Users\\rakes\\OneDrive\\Documents\\Book1.xlsx");
		
		//step2:-open work book in read mode
		Workbook wb=WorkbookFactory.create(fis);
		
		//step-3:-get control of the "org" sheet
		Sheet sh=wb.getSheet("Sheet1");
		
		//step4:-get control of the "1st " row
		Row row=sh.getRow(1);
		
		//step5:- get the control of the "2nd " cell& read the string data
		 Cell cel = row.getCell(2);
	  String data = cel.getStringCellValue();
		
	System.out.println(data);
	
	
		//step6:-close the workbook
	wb.close();
	}

}
