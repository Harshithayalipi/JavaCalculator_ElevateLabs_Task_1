import java.util.Scanner;
public class JavaCalculator {
    // ADD
    public static double add(double a, double b) {
        return a + b;
    }

    // SUB
    public static double subtract(double a, double b) {
        return a - b;
    }

    // MULTIPLY
    public static double multiply(double a, double b) {
        return a * b;
    }

    // DIVIDE
    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return Double.NaN;
        }
        return a / b;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean calciRunning = true;

        System.out.println("Start Using Java Calculator");

        while (calciRunning) {
            System.out.println("Select Operation:");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Exit");

            System.out.print("Choose Operations (1–5): ");
            int choice = scanner.nextInt();

            if (choice == 5) {
                calciRunning = false;
                System.out.println("Exiting Calculator. Thank you,Have a Great Day!");
                break;
            }

            // Input numbers
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            double result = 0;

            switch (choice) {
                case 1:
                    result = add(num1, num2);
                    break;
                case 2:
                    result = subtract(num1, num2);
                    break;
                case 3:
                    result = multiply(num1, num2);
                    break;
                case 4:
                    result = divide(num1, num2);
                    break;
                default:
                    System.out.println("Invalid choice. Select between 1 and 5.");
                    continue;
            }

            System.out.println("Result: " + result);
        }

        scanner.close();
    }

}