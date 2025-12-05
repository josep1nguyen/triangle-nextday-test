package nextday;

public class NextDay {

    public static String nextDay(int day, int month, int year) {
        if (!isValidDate(day, month, year)) {
            return "Invalid";
        }

        int d = day;
        int m = month;
        int y = year;

        d++;

        int daysInMonth = daysInMonth(m, y);
        if (d > daysInMonth) {
            d = 1;
            m++;
            if (m > 12) {
                m = 1;
                y++;
            }
        }

        
        return String.format("%02d/%02d/%04d", d, m, y);

    }

    private static boolean isValidDate(int day, int month, int year) {
        if (year <= 0 || month < 1 || month > 12 || day < 1) {
            return false;
        }
        int dim = daysInMonth(month, year);
        return day <= dim;
    }

    private static int daysInMonth(int month, int year) {
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> isLeapYear(year) ? 29 : 28;
            default -> 0;
        };
    }

    private static boolean isLeapYear(int year) {
        if (year % 400 == 0) return true;
        if (year % 100 == 0) return false;
        return year % 4 == 0;
    }
}
