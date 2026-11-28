package labassignment_2;
import java.util.Scanner;
public class Primeno_analyser {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter lower and upper bound:");
        int low=sc.nextInt();
        int high=sc.nextInt();
        int sum=0;
        for(int i=low;i<=high;i++){
            boolean flag=false;
            if(i==1){
                continue;
            }
            if(i==2){
               System.out.print(i+" "); 
               sum+=i;
               continue;
            }
            for(int j=2;j<i;j++){
                if(i%j==0){
                   flag=true; 
                   break;
                }
            }
            if(flag==false){
                System.out.print(i+" ");
                sum+=i;
            } 
        }
        System.out.println("");
        System.out.println("sum of prime no:"+sum);
    }
}
