package labassignment_2;
import java.util.Scanner;
public class pattern_generation {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter val of n:");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println("");
        }
        int k=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(k+" ");
                k++;
            }
            System.out.println("");
        }
    }
}
