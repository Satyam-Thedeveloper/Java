package labassignment_2;
import java.util.Scanner;
import java.lang.Math;

public class special_no_challenge {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no:");
        int num=sc.nextInt();
        int realnum=num;
         int reverse=0;
         int armstrongsum=0;
         int count=0;
         while(num>0){
            count++;
            int r=num%10;

            reverse*=10;
            reverse+=r;
            num/=10;
         }
         boolean flag=false;
         for(int i=2;i<num;i++){
            if(num%i==0){
               flag=true;
               break;
            }
         }
         if(num==1){
            flag=true;
         }
         if(num==2){
            flag=false;
         }
         if(flag==false){
            System.out.println("prime");
         }
         else{
            System.out.println("not prime");
         }
         if(realnum==reverse){
            System.out.println("no is palindrome");
         }
         else{
            System.out.println("no is not palindrome");
         
         }
         int realno2=realnum;
         while(realnum>0){
            int r=realnum%10;
            armstrongsum+=Math.pow(r,count);
            realnum/=10;
         }
         if(armstrongsum==realno2){
             System.out.println("no is armstrong");
         }
         else{
            System.out.println("no not is armstrong");
         }
    
    }
}
