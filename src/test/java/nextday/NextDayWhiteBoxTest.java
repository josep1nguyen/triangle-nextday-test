package nextday;

import org.testng.Assert;
import org.testng.annotations.Test;

public class NextDayWhiteBoxTest {

    // 1. Nhánh: năm chia hết cho 400 ➜ leap year (true ở dòng year % 400 == 0)
    @Test
    public void testLeapYearDivisibleBy400() {
        // 28/2/2000 ➜ 29/2/2000
        String actual = NextDay.nextDay(28, 2, 2000);
        Assert.assertEquals(actual, "29/02/2000");

        // 29/2/2000 ➜ 01/03/2000
        String actual2 = NextDay.nextDay(29, 2, 2000);
        Assert.assertEquals(actual2, "01/03/2000");
    }

    // 2. Nhánh: năm chia hết cho 100 nhưng không cho 400 ➜ KHÔNG nhuận
    //    (year % 400 != 0, year % 100 == 0)
    @Test
    public void testYearDivisibleBy100ButNot400() {
        // 28/2/1900 là ngày cuối tháng 2 vì 1900 không phải năm nhuận
        String actual = NextDay.nextDay(28, 2, 1900);
        Assert.assertEquals(actual, "01/03/1900");

        // 29/2/1900 là ngày không hợp lệ
        String invalid = NextDay.nextDay(29, 2, 1900);
        Assert.assertEquals(invalid, "Invalid");
    }

    // 3. Nhánh: năm chia hết cho 4 nhưng không cho 100 ➜ leap year “bình thường”
    @Test
    public void testLeapYearDivisibleBy4Not100() {
        // 28/2/2024 ➜ 29/2/2024
        String actual = NextDay.nextDay(28, 2, 2024);
        Assert.assertEquals(actual, "29/02/2024");

        // 29/2/2024 ➜ 01/03/2024
        String actual2 = NextDay.nextDay(29, 2, 2024);
        Assert.assertEquals(actual2, "01/03/2024");
    }

    // 4. Nhánh: không phải năm nhuận, ngày cuối tháng 2
    @Test
    public void testNonLeapYearFebruaryEnd() {
        // 28/2/2023 ➜ 01/03/2023
        String actual = NextDay.nextDay(28, 2, 2023);
        Assert.assertEquals(actual, "01/03/2023");
    }

    // 5. Nhánh invalid ở isValidDate: year <= 0
    @Test
    public void testInvalidYearZero() {
        String actual = NextDay.nextDay(1, 1, 0);
        Assert.assertEquals(actual, "Invalid");
    }

    // 6. Nhánh invalid khác: day < 1
    @Test
    public void testInvalidDayLessThanOne() {
        String actual = NextDay.nextDay(0, 5, 2024);
        Assert.assertEquals(actual, "Invalid");
    }

    // 7. Nhánh invalid qua daysInMonth: ngày > số ngày trong tháng (vd: 31/4)
    @Test
    public void testInvalidDayGreaterThanDaysInMonth() {
        String actual = NextDay.nextDay(31, 4, 2024); // Tháng 4 chỉ có 30 ngày
        Assert.assertEquals(actual, "Invalid");
    }
}
