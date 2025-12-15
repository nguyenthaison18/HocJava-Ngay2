import java.util.Scanner;

public class HienThiCacLoaiHinh {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\nMenu:");
            System.out.println("1. Print the rectangle");
            System.out.println("2. Print square triangle (bottom-left)");
            System.out.println("3. Print square triangle (top-left)");
            System.out.println("4. Print isosceles triangle");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter height: ");
                    int h = input.nextInt();
                    System.out.print("Enter width: ");
                    int w = input.nextInt();
                    for (int i = 0; i < h; i++) {
                        for (int j = 0; j < w; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                case 2:
                    System.out.print("Enter size: ");
                    int n1 = input.nextInt();
                    for (int i = 1; i <= n1; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.print("Enter size: ");
                    int n2 = input.nextInt();
                    for (int i = n2; i >= 1; i--) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                case 4:
                    System.out.print("Enter height: ");
                    int n3 = input.nextInt();
                    for (int i = 1; i <= n3; i++) {
                        for (int j = 1; j <= n3 - i; j++) {
                            System.out.print(" ");
                        }
                        for (int j = 1; j <= (2 * i - 1); j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
        input.close();
    }
}
