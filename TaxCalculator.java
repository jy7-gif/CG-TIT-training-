/**
 * TaxCalculator
 * Calculates annual income tax using four progressive slabs,
 * adds 4% health-and-education cess, and prints net take-home income.
 *
 * Slabs: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, above 12L @ 15%
 */
import java.util.Scanner;

public class TaxCalculator {

    public static void main(String[] args) {
        double income;
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Annual Taxable Income: Rs ");
            income = sc.nextDouble();
        }

        // Slab widths and their rates
        double[] widths = {300000, 400000, 500000, Double.MAX_VALUE};
        double[] rates  = {0.00,   0.05,   0.10,   0.15};

        double baseTax = 0.0;
        double remaining = income;

        for (int i = 0; i < widths.length; i++) {
            double taxable = Math.min(remaining, widths[i]);
            if (taxable <= 0) break;
            baseTax += taxable * rates[i];
            remaining -= taxable;
        }

        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netIncome = income - totalTax;

        System.out.printf("Base Tax       : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%)      : Rs %.2f%n", cess);
        System.out.printf("Total Tax      : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home  : Rs %.2f%n", netIncome);
    }
}