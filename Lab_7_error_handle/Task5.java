package Lab_7_error_handle;

import java.util.Scanner;

public class Task5 {

    static double calculateSquareRoot(double value)
            throws IllegalArgumentException {

        if (value < 0) {
            throw new IllegalArgumentException(
                "Negative number is not allowed."
            );
        }

        return Math.sqrt(value);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        double num = sc.nextDouble();

        try {
            double result = calculateSquareRoot(num);
            System.out.println("Square Root: " + result);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
