
import java.util.Scanner;

public class BetterCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("=================================");
        System.out.println("        SIMPLE CALCULATOR        ");
        System.out.println("=================================");

        do {
            // Menu
            System.out.println("\nChoose an operation:");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter first number: ");
                double num1 = sc.nextDouble();

                System.out.print("Enter second number: ");
                double num2 = sc.nextDouble();

                double result = 0;
                boolean valid = true;

                switch (choice) {
                    case 1:
                        result = num1 + num2;
                        break;
                    case 2:
                        result = num1 - num2;
                        break;
                    case 3:
                        result = num1 * num2;
                        break;
                    case 4:
                        if (num2 != 0) {
                            result = num1 / num2;
                        } else {
                            System.out.println("⚠ Error: Division by zero is not allowed!");
                            valid = false;
                        }
                        break;
                }

                if (valid) {
                    System.out.println("---------------------------------");
                    System.out.println("Result: " + result);
                    System.out.println("---------------------------------");
                }
            } else if (choice != 5) {
                System.out.println("⚠ Invalid choice! Please select between 1-5.");
            }

        } while (choice != 5);

        System.out.println("\n✅ Thank you for using the calculator!");
        sc.close();
    }
}
