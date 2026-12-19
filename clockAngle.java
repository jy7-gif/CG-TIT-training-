/**
 * ClockAngle
 * Calculates the smaller angle between the hour hand and the minute hand
 * of an analog clock for a given hour and minute.
 * The minute hand moves 6 degrees per minute.
 * The hour hand moves 30 degrees per hour plus 0.5 degrees per minute.
 *
 * Hour angle   = (hour % 12) * 30 + minute * 0.5
 * Minute angle = minute * 6
 * Smaller angle = min(difference, 360 - difference)
 * Sample: 3:30 -> 75.0 degrees
 */
import java.util.Locale;
import java.util.Scanner;

public class ClockAngle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Hour   (0-23): ");
        int h = sc.nextInt();
        System.out.print("Minute (0-59): ");
        int m = sc.nextInt();
        sc.close();

        if (h < 0 || h > 23) {
            System.out.println("Invalid hour: " + h);
            return;
        }

        if (m < 0 || m > 59) {
            System.out.println("Invalid minute: " + m);
            return;
        }

        double hourAngle   = (h % 12) * 30 + m * 0.5;
        double minuteAngle = m * 6;

        double diff = Math.abs(hourAngle - minuteAngle);
        String note = "None";

        double smaller = diff;
        if (diff > 180) {             // take the other side of the dial
            smaller = 360 - diff;
            note = "Subtracted from 360";
        }

        System.out.printf(Locale.US, "Time          : %02d:%02d%n", h, m);
        System.out.printf(Locale.US, "Hour Angle    : %.1f%n", hourAngle);
        System.out.printf(Locale.US, "Minute Angle  : %.1f%n", minuteAngle);
        System.out.printf(Locale.US, "Difference    : %.1f%n", diff);
        System.out.printf(Locale.US, "Adjustment    : %s%n", note);
        System.out.printf(Locale.US, "Smaller Angle : %.1f degrees%n", smaller);
    }
}
