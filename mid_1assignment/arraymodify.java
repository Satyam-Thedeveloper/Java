package mid_1assignment;

public class arraymodify {

    static void modify(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] * 2;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println("Before calling modify():");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        modify(arr);

        System.out.println("After calling modify():");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

