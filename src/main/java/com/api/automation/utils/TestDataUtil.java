package com.api.automation.utils;

import com.api.automation.config.ConfigLoader;

import java.io.File;
import java.util.List;
import java.util.Map;

/**
 * Utility class for test data management
 */
public class TestDataUtil {

    /**
     * Load test data from JSON file
     */
    public static Object loadTestDataFromJson(String fileName) {
        String testDataPath = ConfigLoader.getProperty("test.data.path", "src/test/resources/testdata/");
        String filePath = testDataPath + fileName;
        return JsonUtil.readJsonFile(filePath);
    }

    /**
     * Load test data from Excel file
     */
    public static List<Map<String, String>> loadTestDataFromExcel(String fileName, String sheetName) {
        String testDataPath = ConfigLoader.getProperty("excel.data.path", "src/test/resources/testdata/");
        String filePath = testDataPath + fileName;
        return ExcelUtil.readExcelFile(filePath, sheetName);
    }

    /**
     * Get test data directory path
     */
    public static String getTestDataPath() {
        String path = ConfigLoader.getProperty("test.data.path", "src/test/resources/testdata/");
        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return path;
    }

    /**
     * Get list of files in test data directory
     */
    public static File[] getTestDataFiles() {
        File dir = new File(getTestDataPath());
        return dir.listFiles();
    }

    /**
     * Check if test data file exists
     */
    public static boolean testDataFileExists(String fileName) {
        String filePath = getTestDataPath() + fileName;
        return new File(filePath).exists();
    }
}
