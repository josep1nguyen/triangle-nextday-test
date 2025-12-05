package triangle;

import org.apache.poi.ss.usermodel.Row;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import triangle.Triangle.TriangleType;
import util.ExcelUtils;

import java.util.List;

public class TriangleDecFromExcelTest {

    @DataProvider(name = "triangleBvaExcel")
    public Object[][] triangleBvaExcel() throws Exception {
        // Sheet "Triangle", technique "BVA"
        List<Row> rows = ExcelUtils.getRows("Triangle", "Decision");

        Object[][] data = new Object[rows.size()][4];

        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);

            // Cột 2 = Input, dạng "a=0, b=1, c=1"
            String input = ExcelUtils.getStringCell(row, 2);
            // Cột 3 = Result, dạng "Invalid", "Equilateral", ...
            String expectedStr = ExcelUtils.getStringCell(row, 3);

            int[] sides = parseTriangleInput(input);
            TriangleType expected = mapExpectedTriangle(expectedStr);

            data[i][0] = sides[0]; // a
            data[i][1] = sides[1]; // b
            data[i][2] = sides[2]; // c
            data[i][3] = expected;
        }

        return data;
    }

    private int[] parseTriangleInput(String input) {
        // "a=0, b=1, c=1"
        String[] parts = input.split(",");
        int[] result = new int[3];

        for (int i = 0; i < 3; i++) {
            String[] kv = parts[i].split("=");
            result[i] = Integer.parseInt(kv[1].trim());
        }
        return result;
    }

    private TriangleType mapExpectedTriangle(String s) {
        String upper = s.trim().toUpperCase();
        switch (upper) {
            case "EQUILATERAL":
                return TriangleType.EQUILATERAL;
            case "ISOSCELES":
                return TriangleType.ISOSCELES;
            case "SCALENE":
                return TriangleType.SCALENE;
            default:
                return TriangleType.INVALID; // cho "Invalid" hoặc bất kỳ cái gì khác
        }
    }

    @Test(dataProvider = "triangleBvaExcel")
    public void testTriangleBvaExcel(int a, int b, int c, TriangleType expected) {
        TriangleType actual = Triangle.classify(a, b, c);
        Assert.assertEquals(actual, expected);
    }
}
