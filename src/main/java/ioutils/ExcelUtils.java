package ioutils;

import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ExcelUtils {

    private Workbook workbook;
    private Sheet sheet;

    public ExcelUtils(String filepath, String sheetname) {

        try {
            FileInputStream fis = new FileInputStream(filepath);
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetname);

        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public int getRowCount() {
        return sheet.getLastRowNum() + 1;
    }

    public int getColumnCount() {
        Row row = sheet.getRow(0);
        return row.getLastCellNum();
    }

    public String getCellData(int rownum, int colnum) {
        Row row = sheet.getRow(rownum);
        if (row == null) {
            return "";
        }
        Cell cell = row.getCell(colnum);
        if (cell == null) {
            return "";
        }
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }

    //write a method to read data from excel into List<Map<String, String>>

    /**
     * Reads the sheet into a List of Maps where each Map represents a row and keys
     * are taken from the first (header) row of the sheet.
     * Empty rows are skipped. Cell values are returned as Strings using DataFormatter.
     *
     * @return list of row maps (header->cellValue)
     */
    public List<Map<String, String>> getDataAsListOfMaps() {
        List<Map<String, String>> result = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();

        Row headerRow = sheet.getRow(0);
        if (headerRow == null) {
            return result;
        }

        int lastRow = sheet.getLastRowNum();
        int cols = headerRow.getLastCellNum();

        // read headers
        List<String> headers = new ArrayList<>();
        for (int c = 0; c < cols; c++) {
            Cell headerCell = headerRow.getCell(c);
            String header = headerCell == null ? "" : formatter.formatCellValue(headerCell).trim();
            headers.add(header);
        }

        // read each data row and map header->value
        for (int r = 1; r <= lastRow; r++) {
            Row row = sheet.getRow(r);
            if (row == null) {
                continue;
            }
            Map<String, String> rowMap = new HashMap<>();
            boolean allBlank = true;
            for (int c = 0; c < cols; c++) {
                Cell cell = row.getCell(c);
                String value = cell == null ? "" : formatter.formatCellValue(cell);
                if (!value.trim().isEmpty()) {
                    allBlank = false;
                }
                String key = headers.get(c);
                rowMap.put(key, value);
            }
            if (!allBlank) {
                result.add(rowMap);
            }
        }

        return result;
    }

public void closeWorkbook() {
    try {
        if (workbook != null) {
            workbook.close();
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    }


}
