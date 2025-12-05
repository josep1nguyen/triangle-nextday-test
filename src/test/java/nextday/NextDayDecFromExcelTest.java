package nextday;

import org.apache.poi.ss.usermodel.Row;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import util.ExcelUtils;

import java.util.List;

public class NextDayDecFromExcelTest {

    @DataProvider(name = "nextDayBvaExcel")
    public Object[][] nextDayBvaExcel() throws Exception {
        // Sheet "NextDay", technique "BVA"
        List<Row> rows = ExcelUtils.getRows("NextDay", "Decision");

        Object[][] data = new Object[rows.size()][4];

        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);

            // Cột 2 = Input, dạng "31/1/2024"
            String input = ExcelUtils.getStringCell(row, 2);
            // Cột 3 = Result, dạng "Invalid" hoặc "1/2/2024"
            String expected = ExcelUtils.getStringCell(row, 3);

            int[] dmy = parseNextDayInput(input);

            data[i][0] = dmy[0]; // day
            data[i][1] = dmy[1]; // month
            data[i][2] = dmy[2]; // year
            data[i][3] = expected;
        }

        return data;
    }

    private int[] parseNextDayInput(String input) {
        // "31/1/2024"
        String[] parts = input.split("/");
        int[] result = new int[3];
        result[0] = Integer.parseInt(parts[0].trim());
        result[1] = Integer.parseInt(parts[1].trim());
        result[2] = Integer.parseInt(parts[2].trim());
        return result;
    }

    @Test(dataProvider = "nextDayBvaExcel")
    public void testNextDayBvaExcel(int day, int month, int year, String expected) {
        String actual = NextDay.nextDay(day, month, year);
        Assert.assertEquals(actual, expected);
    }
}
