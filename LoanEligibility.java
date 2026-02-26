import java.util.Scanner;

public class LoanEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Salary: ");
        int salary = sc.nextInt();

        System.out.print("Enter CIBIL Score: ");
        int cibil = sc.nextInt();

        if (age >= 21) {
            if (salary >= 25000) {
                if (cibil >= 700) {
                    System.out.println("Loan Approved");
                } else {
                    System.out.println("Loan Rejected: Low CIBIL Score");
                }
            } else {
                System.out.println("Loan Rejected: Salary too low");
            }
        } else {
            System.out.println("Loan Rejected: Age below 21");
        }
    }
}