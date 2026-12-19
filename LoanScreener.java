import java.util.Scanner;

public class LoanScreener {

    static String screenLoan(int score, double income, double debt) {
    
        if (score < 600) {
            return "Rejected";
        }
        
        if (score >= 750 && debt <= 40) {
            return "Approved (Prime 9.0%)";
        }
        
        if (score >= 600 && score <= 749 && debt <= 35 && income >= 400000) {
            return "Approved (Standard 11.5%)";
        }
        
        return "Manual Review";
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Credit Score: ");
            int score = sc.nextInt();

            System.out.print("Annual Income: Rs ");
            double income = sc.nextDouble();

            System.out.print("Debt Ratio (%): ");
            double debt = sc.nextDouble();

            System.out.println("Loan Decision: " + screenLoan(score, income, debt));
        }
    }
}