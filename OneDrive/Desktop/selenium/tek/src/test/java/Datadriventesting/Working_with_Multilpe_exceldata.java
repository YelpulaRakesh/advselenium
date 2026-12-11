package Datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Working_with_Multilpe_exceldata {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub

		FileInputStream fis= new FileInputStream("./src/test/resources/ExcelFile/Book1.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		int LastRow = sh.getLastRowNum();
		
//		double data = sh.getRow(1).getCell(3).getNumericCellValue();
//		System.out.println(data);
//		wb.close();
		// ANOTHER METHOD******************
		for(int i=0; i<= LastRow;i++){
			Row row=sh.getRow(i);
			String cl1=row .getCell(2).toString();
 		 
    System.out.println(cl1);
		}
		
			}

}
