import java.util.Scanner;
public class LoanApprovalProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the credit score : ");
        int score = sc.nextInt();
        System.out.println("Enter Annual Income : ");
        double income = sc.nextDouble();
        System.out.print("Enter Debt Ratio: ");
        double debt = sc.nextDouble();
        if (score < 600) {
            System.out.println("Loan Decision: Rejected");
        }
        else if (score >= 750 && debt <= 40) {
            System.out.println("Loan Decision: Approved (Prime 9.0%)");
        }
        else if (score <= 749 && debt <= 35 && income >= 400000) {
            System.out.println("Loan Decision: Approved (Standard 11.5%)");
        }
        else {
            System.out.println("Loan Decision: Manual Review");
        }
    }
}
