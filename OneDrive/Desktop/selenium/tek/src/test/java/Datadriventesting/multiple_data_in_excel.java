package Datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class multiple_data_in_excel {

	public static void main(String[] args) throws  IOException {
		// TODO Auto-generated method stub
 String exceptedTestId="";
 FileInputStream fis=new FileInputStream("./src/test/resources/ExcelFile/Book1.xlsx");
 Workbook wb=WorkbookFactory.create(fis);
 Sheet sh=wb.getSheet("Sheet1");
  int rowCount=sh.getLastRowNum();
  
  
  for(int i=0;i<=rowCount;i++) {
	  Row row=sh.getRow(i);
	  String data=row.getCell(1).toString();
	  System.out.println(data);
	  }
  wb.close();
	}

}
