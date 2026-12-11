package testscripts;

import utility.ExcelUtility;

public class exceltest {

    public static void main(String[] args) throws Exception {

        ExcelUtility eu = new ExcelUtility();

        String data = eu.getDataFromExcelFile("Sheet1", 0, 0);

        System.out.println(data);
    }
}