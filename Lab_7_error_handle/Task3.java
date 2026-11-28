package Lab_7_error_handle;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number as a string: ");
        String str = sc.nextLine();

        try {
            int num = Integer.parseInt(str);
            System.out.println("Converted Integer: " + num);
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format.");
        }

        sc.close();
    }
}
