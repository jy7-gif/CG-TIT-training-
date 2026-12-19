import java.util.Scanner;

public class FreightTariff {

    static double zoneRate(char zone) {
        switch (Character.toUpperCase(zone)) {
            case 'N' -> {
                return 12;
            }
            case 'S' -> {
                return 15;
            }
            case 'E' -> {
                return 18;
            }
            case 'W' -> {
                return 14;
            }
            default -> throw new IllegalArgumentException("Invalid zone: " + zone);
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Zone (N/S/E/W): ");
            char zone = sc.next().charAt(0);

            System.out.print("Weight (kg): ");
            double weight = sc.nextDouble();

            System.out.print("Hazardous (Yes/No): ");
            boolean hazardous = sc.next().equalsIgnoreCase("Yes");

            System.out.print("Priority (Yes/No): ");
            boolean priority = sc.next().equalsIgnoreCase("Yes");

            double base = weight * zoneRate(zone);
            double heavyFee = (weight > 50) ? 0.10 * base : 0.0;
            double hazardFee = hazardous ? 500.00 : 0.0;

            double total = base + heavyFee + hazardFee;
            if (priority) {
                total *= 1.25;
            }

            System.out.printf("Zone Base Charge  : Rs %.2f%n", base);
            System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
            System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
            System.out.printf("Priority Total    : Rs %.2f%n", total);
        }
    }
}