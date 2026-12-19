/**
 * FreightTariff
 * Calculates the full freight charge for a shipment using a zone rate,
 * adds a 10% heavy-load fee (weight > 50 kg), a Rs 500 hazard escort fee,
 * and applies a 1.25 multiplier for priority overnight service.
 *
 * Zones: N = Rs 12/kg, S = Rs 15/kg, E = Rs 18/kg, W = Rs 14/kg
 */
import java.util.Scanner;

public class FreightTariff {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Zone (N/S/E/W): ");
        char zone = Character.toUpperCase(sc.next().charAt(0));
        System.out.print("Weight (kg): ");
        double weight = sc.nextDouble();
        System.out.print("Hazardous (Yes/No): ");
        boolean hazardous = sc.next().equalsIgnoreCase("Yes");
        System.out.print("Priority (Yes/No): ");
        boolean priority = sc.next().equalsIgnoreCase("Yes");
        sc.close();

        // Zone codes and their rates per kg
        char[] zones   = {'N', 'S', 'E', 'W'};
        double[] rates = {12,   15,  18,  14};

        double rate = -1;
        for (int i = 0; i < zones.length; i++) {
            if (zones[i] == zone) {
                rate = rates[i];
                break;
            }
        }

        if (rate < 0) {
            System.out.println("Invalid zone: " + zone);
            return;
        }

        double baseCharge = weight * rate;
        double heavyFee   = (weight > 50) ? baseCharge * 0.10 : 0.0;
        double hazardFee  = hazardous ? 500.00 : 0.0;

        double combined = baseCharge
