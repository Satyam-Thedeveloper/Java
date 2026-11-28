package mid_1assignment;

public class ArrayOperations {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 34, 28, 19, 40, 16, 9, 25};

        int sum = 0;
        int largest = arr[0];
        int smallest = arr[0];
        int even = 0;
        int odd = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (arr[i] > largest) {
                largest = arr[i];
            }

            if (arr[i] < smallest) {
                smallest = arr[i];
            }

            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        double average = (double) sum / arr.length;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
        System.out.println("Largest = " + largest);
        System.out.println("Smallest = " + smallest);
        System.out.println("Even elements = " + even);
        System.out.println("Odd elements = " + odd);
    }    
}
