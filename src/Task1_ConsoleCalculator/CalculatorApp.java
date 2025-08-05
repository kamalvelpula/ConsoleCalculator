package Task1_ConsoleCalculator;

import java.util.Scanner;

public class CalculatorApp {
	public static double add(double a, double b) { // method of add
        return a + b;
    }

    
    public static double subtract(double a, double b) { // Method for sub
        return a - b;
    }

   
    public static double multiply(double a, double b) { // Method for multi
        return a * b;
    }

   
    public static double divide(double a, double b) {  // Method for divi
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        boolean continueCalc = true;

        System.out.println("===== Java Console Calculator =====");

        while (continueCalc) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Exit");

            System.out.print("Enter your choice (1-5): ");
            int choice = s.nextInt();

            if (choice == 5) {
                continueCalc = false;
                System.out.println("Thank you for using the calculator. Goodbye!");
                break;
            }

            // Take numbers as input
            System.out.print("Enter first number: ");
            double n1 = s.nextDouble();

            System.out.print("Enter second number: ");
            double n2 = s.nextDouble();

            double result = 0;

            switch (choice) {
                case 1:
                    result = add(n1, n2);
                    break;
                case 2:
                    result = subtract(n1, n2);
                    break;
                case 3:
                    result = multiply(n1, n2);
                    break;
                case 4:
                    result = divide(n1, n2);
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
                    continue;
            }

            System.out.println("Result: " + result);
        }
    }
}
