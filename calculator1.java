
import java.util.Scanner;


public class calculator1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        while (true) { 
            System.out.println("\n select operation: ");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            if (choice == 5) {
                System.out.println("Exiting...");
                break;
            }

            System.out.print("Enter first number: ");
            int num1 = scanner.nextInt();
            System.out.print("Enter second number: ");
            int num2 = scanner.nextInt();

            switch (choice) {
                case 1 -> System.out.println("Addition: " + (num1 + num2));
                case 2 -> System.out.println("Subtraction: " + (num1 - num2));
                case 3 -> System.out.println("Multiplication: " + (num1 * num2));
                case 4 -> {
                    if (num2 != 0) {
                        System.out.println("Division: " + (num1 / num2));
                    } else {
                        System.out.println("Division by zero error");
                    }
                }
                default -> System.out.println("Invalid choice");
            }
            }
        }
    }
    
}
