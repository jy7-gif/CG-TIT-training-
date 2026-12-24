
import java.util.Scanner;

public class TrainArrival {

    static String arrivalTime(String departure, int duration) {
        String[] parts = departure.trim().split(":");
        int h = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);

        int t = h * 60 + m + duration;
        int d = t / 1440;
        int r = t % 1440;

        String result = String.format("%02d:%02d", r / 60, r % 60);
        if (d > 0) {
            result += " (+" + d + (d > 1 ? " days)" : " day)");
        }
        return result;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Departure (HH:MM): ");
            String departure = sc.nextLine();
            System.out.print("Travel duration (minutes): ");
            int duration = sc.nextInt();
            System.out.println("Arrival Time: " + arrivalTime(departure, duration));
        }
    }
}