package ioutils;

import javax.sound.midi.SysexMessage;

public class ExcelUtilsTest {

    public static void main(String[] args){

        String filepath = "src/test/resources/Testdata/Login.xlsx";
        String sheet = "sheet1";

        ExcelUtils excel = new ExcelUtils(filepath, sheet);

        int rows = excel.getRowCount();
        System.out.println("Number of rows: " + rows);

        int cols = excel.getColumnCount();
        System.out.println("Number of columns: " + cols);


        String username = excel.getCellData(1,0);
        String password = excel.getCellData(1,1);
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        System.out.println("\nReading all data from the sheet:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                String data = excel.getCellData(i,j);
                System.out.print(data + "\t");
            }
            System.out.println();
        }

        excel.closeWorkbook();

        System.out.println("Workbook closed successfully.");











    }





















}
