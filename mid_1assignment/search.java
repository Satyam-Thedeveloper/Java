package mid_1assignment;
import java.util.Scanner;
public class search {

    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 34, 45, 28, 40};
        Scanner sc=new Scanner(System.in);
        System.out.println("enter elemnet want to search:");
        int target=sc.nextInt();
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println("element found at idx "+i);
                count=1;
                break;
            }
        }
       if(count==0){
        System.out.println("element not found");
       }
    }
}
