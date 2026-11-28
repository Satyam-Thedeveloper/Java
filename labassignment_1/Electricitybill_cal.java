package labassignment_1;
import java.util.Scanner;
public class Electricitybill_cal {
    public static void main(String[] args){
         Scanner scanner =new Scanner(System.in);
         System.out.println("enter no of electricity unit consumed :");
         int unit=scanner.nextInt();
         int bill=0;
         if(unit<=100){
            bill=2*unit;
         }
         else if(unit<=200){
            bill=2*100 + (unit-100)*3;
         }
         else if(unit<=500){
            bill=2*100 +3*100 +(unit-200)*5;
         }
         else{
            bill=8*unit;
         }
         if(bill>2000){
            bill+=bill/10;
         }
         System.out.println("bill :"+bill);


    }
}
