package labassignment_1;
import java.util.Scanner;
public class menu_driven_calculator {
    public static void main(String[] args){
         Scanner sc=new Scanner(System.in);
         System.out.println("enter two no :");
         float a,b;
         a=sc.nextFloat();
         b=sc.nextFloat();
         boolean flag=true;

         while(flag){
             System.out.println("enter operation no:");
             System.out.println("addition operation: 1");
             System.out.println("substraction operation no: 2");
             System.out.println("multiplication operation no: 3");
             System.out.println("division operation no: 4");
             System.out.println("exit operation no: 5");
             int operator=sc.nextInt();
             switch (operator) {
                case 1:
                    System.out.println(a+b);
                    break;
                case 2:
                    System.out.println(a-b);
                    break;
                case 3:
                    System.out.println(a*b);
                    break;
                case 4:
                    if(b==0){
                        System.out.println("division by zero is undefined");
                    }
                    else{
                         System.out.println(a/b);
                    }
                    break;
                case 5:
                    flag=false;
                    break;
                default:
                    break;
             }
        }
    
    }
    
}
