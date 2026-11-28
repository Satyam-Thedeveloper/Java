package mid_1assignment;

public class sec_largest {
    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 3, 5, 10, 9};

        int largest = arr[0];
        int second = 0;
        boolean foundSecond = false;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
                foundSecond = true;
            } else if (arr[i] < largest) {
                if (!foundSecond || arr[i] > second) {
                    second = arr[i];
                    foundSecond = true;
                }
            }
        }

        System.out.println("Largest = " + largest);

        if (foundSecond) {
            System.out.println("Second Largest = " + second);
        } else {
            System.out.println("No distinct second-largest element");
        }
    }
}
