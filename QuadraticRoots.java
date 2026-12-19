import java.util.Scanner;

public class QuadraticRoots {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Coefficients: a = ");
            double a = sc.nextDouble();
            System.out.print("b = ");
            double b = sc.nextDouble();
            System.out.print("c = ");
            double c = sc.nextDouble();

            if (a == 0) {
                System.out.println("Invalid input: 'a' must not be zero.");
                return;
            }

            double d = b * b - 4 * a * c;

            if (d > 0) {
                double sqrtD = Math.sqrt(d);
                double r1 = (-b + sqrtD) / (2 * a);
                double r2 = (-b - sqrtD) / (2 * a);
                System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", d);
                System.out.printf("Root 1: %.2f | Root 2: %.2f%n", r1, r2);
            } else if (d == 0) {
                double r = -b / (2 * a);
                if (r == 0) r = 0.0; // avoids printing "-0.00"
                System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root%n", d);
                System.out.printf("Root 1: %.2f | Root 2: %.2f%n", r, r);
            } else {
                System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)%n", d);
            }
        }
    }
}