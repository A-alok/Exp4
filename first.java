// File name: first.java
import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        // Create a scanner object for taking user input
        Scanner scanner = new Scanner(System.in);

        // Prompt user for two numbers
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();

        // Calculate the sum
        int sum = num1 + num2;

        // Display the result
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);

        // Close the scanner object
        scanner.close();
    }
}

