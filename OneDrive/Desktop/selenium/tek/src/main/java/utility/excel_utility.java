	package utility;

	import java.io.FileInputStream;
	import org.apache.poi.ss.usermodel.*;

	public class excel_utility {

	    public String getData(String Sheet1, int row, int cell) throws Exception {

	        FileInputStream fis = new FileInputStream("./src/test/resources/ExcelFile/Book1.xlsx");

	        Workbook wb = WorkbookFactory.create(fis);

	        Sheet sh = wb.getSheet(Sheet1);

	        String data = sh.getRow(row).getCell(cell).getStringCellValue();

	        wb.close();
	        fis.close();

	        return data;
	    }
	}
