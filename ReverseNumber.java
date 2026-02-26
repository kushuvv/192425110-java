import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int reverse = 0;

        do {
            reverse = reverse * 10 + num % 10;
            num /= 10;
        } while (num != 0);

        System.out.println("Reversed number = " + reverse);
    }
}