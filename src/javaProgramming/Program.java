package javaProgramming;
import java.util.Scanner;

public class Program {
    public static int findProduct(int num) {
        int product = 1; // Start with 1 because we're multiplying
        int rem = 0;

        while (num != 0) {
            rem = num % 10;         // Get the last digit
            product = product * rem; // Multiply with product
            num = num / 10;         // Remove last digit
        }

        return product; // Return the final product
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Create scanner object

        System.out.print("Enter a number: ");
        int num = sc.nextInt(); // Read user input

        System.out.println("Program starts...");
        System.out.println("The product of digits is: " + findProduct(num));
        System.out.println("Program ends...");

         // Close scanner (good practice)
    }
}
