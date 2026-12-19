import java.util.Scanner;

public class NextDate {

    static boolean isLeap(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    static int daysInMonth(int m, int y) {
        if (m == 2) {
            return isLeap(y) ? 29 : 28;
        }
        if (m == 4 || m == 6 || m == 9 || m == 11) {
            return 30;
        }
        return 31;
    }

    static int[] nextDate(int d, int m, int y) {
        if (d < daysInMonth(m, y)) {
            return new int[]{d + 1, m, y};
        }
        d = 1;
        m++;
        if (m > 12) {
            m = 1;
            y++;
        }
        return new int[]{d, m, y};
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Current Date (DD-MM-YYYY): ");
            String[] parts = sc.nextLine().trim().split("-");
            int d = Integer.parseInt(parts[0]);
            int m = Integer.parseInt(parts[1]);
            int y = Integer.parseInt(parts[2]);

            int[] next = nextDate(d, m, y);
            System.out.printf("Next Date: %02d-%02d-%d%n", next[0], next[1], next[2]);
        }
    }
}