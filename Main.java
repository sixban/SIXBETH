import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Simple Console Calculator");
        System.out.println("Operations: +, -, *, /");
        System.out.println("Type 'exit' to quit\n");

        while (true) {
            System.out.print("Enter first number: ");
            if (scanner.hasNextDouble()) {
                double num1 = scanner.nextDouble();

                System.out.print("Enter operator (+, -, *, /): ");
                String op = scanner.next();

                System.out.print("Enter second number: ");
                double num2 = scanner.nextDouble();

                double result = 0;
                boolean validOp = true;

                switch (op) {
                    case "+":
                        result = num1 + num2;
                        break;
                    case "-":
                        result = num1 - num2;
                        break;
                    case "*":
                        result = num1 * num2;
                        break;
                    case "/":
                        if (num2 != 0) {
                            result = num1 / num2;
                        } else {
                            System.out.println("Error: Cannot divide by zero!");
                            validOp = false;
                        }
                        break;
                    default:
                        System.out.println("Invalid operator!");
                        validOp = false;
                }

                if (validOp) {
                    System.out.println("Result: " + num1 + " " + op + " " + num2 + " = " + result);
                }
                System.out.println();
            } else {
                String input = scanner.next();
                if (input.equalsIgnoreCase("exit")) {
                    break;
                } else {
                    System.out.println("Invalid input. Please enter a number.");
                }
            }
        }

        System.out.println("Calculator closed.");
        scanner.close();
    }
}
