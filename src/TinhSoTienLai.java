import java.util.Scanner;

public class TinhSoTienLai {
    public static void main(String[] args) {
        double money = 1.0;
        int month = 1;
        double interesRate = 1.0;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter investment amount: ");
        money = input.nextDouble();
        System.out.println("Enter number of months: ");
        month = input.nextInt();
        System.out.println("Enter annual interest rate in percentage: ");
        interesRate = input.nextDouble();
        double totalInterest = 0;
        for (int i = 1; i <= month; i++) {
            totalInterest += money * (interesRate / 100) / 12 * month;
            System.out.println("Total of interest: " + totalInterest);
        }
    }
}
