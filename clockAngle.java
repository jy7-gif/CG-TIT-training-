import java.util.Scanner;

class clockAngle {

    static double calculateClockAngle(int hour, int minute) {
        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;
        double diff = Math.abs(hourAngle - minuteAngle);
        return Math.min(diff, 360 - diff);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Time: ");
            String[] parts = sc.nextLine().trim().split(":");
            int hour = Integer.parseInt(parts[0].trim());
            int minute = Integer.parseInt(parts[1].trim());

            double angle = calculateClockAngle(hour, minute);
            System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n", hour, minute, angle);
        }
    }
}