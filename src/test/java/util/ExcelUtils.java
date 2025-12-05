package util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtils {

    // File trong src/test/resources/data
    private static final String FILE_PATH = "/data/testcases_triangle_nextday.xlsx";

    // Lấy tất cả row trong 1 sheet có technique nhất định (BVA, EP, Decision, Comb)
    public static List<Row> getRows(String sheetName, String technique) throws Exception {
        InputStream is = ExcelUtils.class.getResourceAsStream(FILE_PATH);
        if (is == null) {
            throw new RuntimeException("Không tìm thấy file " + FILE_PATH);
        }

        List<Row> result = new ArrayList<>();
        try (Workbook workbook = new XSSFWorkbook(is)) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Không tìm thấy sheet: " + sheetName);
            }

            DataFormatter formatter = new DataFormatter();

            int lastRow = sheet.getLastRowNum();
            // Dòng 0 là header
            for (int i = 1; i <= lastRow; i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                // Cột 1 = "TC Description"
                Cell descCell = row.getCell(1);
                if (descCell == null) continue;

                String desc = formatter.formatCellValue(descCell).trim();
                // Ví dụ: "Triangle - BVA - a=0, b=1, c=1"
                String[] parts = desc.split(" - ");
                if (parts.length < 2) continue;

                String tech = parts[1].trim(); // BVA / EP / Decision / Comb

                if (tech.equalsIgnoreCase(technique)) {
                    result.add(row);
                }
            }
        }

        return result;
    }

    // Helper: đọc cell thành String
    public static String getStringCell(Row row, int colIndex) {
        DataFormatter formatter = new DataFormatter();
        Cell cell = row.getCell(colIndex);
        return formatter.formatCellValue(cell).trim();
    }
}
