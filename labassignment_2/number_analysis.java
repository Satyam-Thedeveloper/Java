package labassignment_2;
import java.util.Scanner;
public class number_analysis {
    public static void main(String[] args){
         Scanner sc=new Scanner(System.in);
         System.out.println("enter no:");
         int num=sc.nextInt();
         int realnum=num;
         int count=0;
         int sum=0;
         int reverse=0;
         boolean flag=true;
         if(num<0){
            num=(-1)*num;
            flag=false;
         }
         while(num>0){
            int r=num%10;
            sum+=r;
            reverse*=10;
            reverse+=r;
            count+=1;
            num/=10;
         }
         if(flag==false){
            reverse=(-1)*reverse;
         }
         System.out.println("no of digits:"+count);
         System.out.println("sum of digits:"+sum);
         System.out.println("reverse no:"+reverse);
         if(realnum==reverse){
            System.out.println("no is palindrome");
         }
         else{
            System.out.println("no is not palindrome");
         
         }
         
         
         
    }
}
