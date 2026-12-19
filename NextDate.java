/**
 * NextDate
 * Calculates tomorrow's exact calendar date for a given day, month and year.
 * Handles 30-day and 31-day months, leap-year February (29 vs 28 days),
 * and rolls 31 December over to 01 January of the next year.
 *
 * Leap year: divisible by 4 and not by 100, or divisible by 400
 * Sample: 28-02-2024 -> 29-02-2024
 */
import java.util.Scanner;

public class NextDate {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Day   (1-31): ");
        int d = sc.nextInt();
        System.out.print("Month (1-12): ");
        int m = sc.nextInt();
        System.out.print("Year        : ");
        int y = sc.nextInt();
        sc.close();

        // Month numbers and their normal lengths (February adjusted below)
        int[] months  = {1,  2,  3,  4,  5,  6,  7,  8,  9,  10, 11, 12};
        int[] lengths = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        int monthLen = -1;
        for (int i = 0; i < months.length; i++) {
            if (months[i] == m) {
                monthLen = lengths[i];
                break;
            }
        }

        if (monthLen < 0) {
            System.out.println("Invalid month: " + m);
            return;
        }

        boolean leap = (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
        if (m == 2 && leap) {
            monthLen = 29;
        }

        if (d < 1 || d > monthLen) {
            System.out.println("Invalid day " + d + " for month " + m + ", year " + y);
            return;
        }

        int nd = d + 1;
        int nm = m;
        int ny = y;
        String rollover = "None";

        if (nd > monthLen) {          // month rollover
            nd = 1;
            nm++;
            rollover = "Month";
            if (nm > 12) {            // year rollover
                nm = 1;
                ny++;
                rollover = "Year";
            }
        }

        System.out.printf("Current Date  : %02d-%02d-%d%n", d, m, y);
        System.out.printf("Leap Year     : %s%n", leap ? "Yes" : "No");
        System.out.printf("Days in Month : %d%n", monthLen);
        System.out.printf("Rollover      : %s%n", rollover);
        System.out.printf("Next Date     : %02d-%02d-%d%n", nd, nm, ny);
    }
}
