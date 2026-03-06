package com.demoqa.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Map;

/**
 * Facade over ExcelUtils that provides convenient per-sheet data access.
 * All test data is read from src/test/resources/testdata/TestData.xlsx
 */
public class ExcelDataProvider {

    private static final Logger log = LogManager.getLogger(ExcelDataProvider.class);

    // Resolve path relative to project root so it works from any working directory
    private static final String EXCEL_PATH = System.getProperty("testdata.path",
            "src/test/resources/testdata/TestData.xlsx");

    private ExcelDataProvider() {}

    /** Returns all rows for a given sheet as a list of column→value maps. */
    public static List<Map<String, String>> getSheetData(String sheetName) {
        log.debug("Loading test data from sheet: {}", sheetName);
        return ExcelUtils.getTestData(EXCEL_PATH, sheetName);
    }

    /** Returns a single row (0-indexed among data rows, header excluded). */
    public static Map<String, String> getRow(String sheetName, int rowIndex) {
        List<Map<String, String>> rows = getSheetData(sheetName);
        if (rowIndex >= rows.size()) {
            throw new IllegalArgumentException(
                    "Row " + rowIndex + " does not exist in sheet '" + sheetName +
                    "' (total rows: " + rows.size() + ")");
        }
        return rows.get(rowIndex);
    }

    /** Returns cell value for a specific sheet, row, and column. */
    public static String getValue(String sheetName, int rowIndex, String columnName) {
        return getRow(sheetName, rowIndex).getOrDefault(columnName, "");
    }

    // ── Convenience sheet accessors ──────────────────────────────────────────

    public static List<Map<String, String>> textBoxData()      { return getSheetData("TextBox"); }
    public static List<Map<String, String>> webTablesData()    { return getSheetData("WebTables"); }
    public static List<Map<String, String>> practiceFormData() { return getSheetData("PracticeForm"); }
    public static List<Map<String, String>> buttonsData()      { return getSheetData("Buttons"); }
    public static List<Map<String, String>> checkBoxData()     { return getSheetData("CheckBox"); }
    public static List<Map<String, String>> sliderData()       { return getSheetData("Slider"); }
    public static List<Map<String, String>> droppableData()    { return getSheetData("Droppable"); }
    public static List<Map<String, String>> modalDialogsData() { return getSheetData("ModalDialogs"); }
    public static List<Map<String, String>> bookStoreData()    { return getSheetData("BookStore"); }
}
