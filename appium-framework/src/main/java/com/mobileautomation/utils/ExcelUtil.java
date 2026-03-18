package com.mobileautomation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * US_04 - Data-Driven Testing utility.
 * Reads test data from Excel (.xlsx) files.
 *
 * FIX: Replaced Java 14 switch expression with Java 11 compatible
 *      traditional switch statement to fix:
 *      "switch expressions are not supported in -source 11"
 *
 * Usage:
 *   Object[][] data = ExcelUtil.getTestData("src/test/resources/testdata/login_data.xlsx", "LoginTests");
 */
public class ExcelUtil {

    private static final Logger log = LogManager.getLogger(ExcelUtil.class);

    private ExcelUtil() {}

    /**
     * Returns a 2D Object array suitable for TestNG @DataProvider.
     * Row 0 is the header row (column names). Each subsequent row becomes
     * a Map<String, String> keyed by header name.
     */
    public static Object[][] getTestData(String filePath, String sheetName) {
        List<Map<String, String>> rows = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) throw new IllegalArgumentException("Sheet not found: " + sheetName);

            Row headerRow = sheet.getRow(0);
            int colCount  = headerRow.getLastCellNum();

            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;

                Map<String, String> rowData = new LinkedHashMap<>();
                for (int c = 0; c < colCount; c++) {
                    String header = getCellValue(headerRow.getCell(c));
                    String value  = getCellValue(row.getCell(c));
                    rowData.put(header, value);
                }
                rows.add(rowData);
            }
            log.info("Loaded {} rows from sheet '{}' in '{}'", rows.size(), sheetName, filePath);

        } catch (IOException e) {
            log.error("Failed to read Excel: {}", e.getMessage());
            throw new RuntimeException("Excel read failed: " + filePath, e);
        }

        Object[][] result = new Object[rows.size()][1];
        for (int i = 0; i < rows.size(); i++) result[i][0] = rows.get(i);
        return result;
    }

    /**
     * Converts a Cell to String value.
     *
     * IMPORTANT: Uses traditional switch statement (Java 11 compatible).
     * Do NOT refactor to switch expression (->  arrow syntax) as that
     * requires Java 14+ and will break builds configured for source 11.
     */
    private static String getCellValue(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                // Handle both integers and decimals stored as numeric
                double numVal = cell.getNumericCellValue();
                if (numVal == Math.floor(numVal)) {
                    return String.valueOf((long) numVal);
                }
                return String.valueOf(numVal);
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                // For formula cells, return the cached result as string
                try {
                    double formulaVal = cell.getNumericCellValue();
                    if (formulaVal == Math.floor(formulaVal)) {
                        return String.valueOf((long) formulaVal);
                    }
                    return String.valueOf(formulaVal);
                } catch (Exception e) {
                    try {
                        return cell.getStringCellValue().trim();
                    } catch (Exception ex) {
                        return "";
                    }
                }
            case BLANK:
                return "";
            default:
                return "";
        }
    }
}
