package Datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelTest {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
FileInputStream fis= new FileInputStream("./src/test/resources/ExcelFile/Book1.xlsx");
Workbook wb=WorkbookFactory.create(fis);
Sheet sh=wb.getSheet("Sheet1");
Row row=sh.getRow(1);
Cell cel=row.createCell(3);
cel.setCellType(CellType.STRING);
cel.setCellValue("pass");


FileOutputStream fos=new FileOutputStream("./src/test/resources/ExcelFile/Book1.xlsx");
wb.write(fos);
wb.close();
System.out.println("****Executed*****");
	}

}
