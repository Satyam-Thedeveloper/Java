package labassignment_1;
import java.util.Scanner;
public class triangleanalyser {
    public static void main(String[] args){
     Scanner scanner=new Scanner(System.in);
     int a,b,c;
     System.out.println("enter sides of triangle:");
     a=scanner.nextInt();
     b=scanner.nextInt();
     c=scanner.nextInt();
     if(a+b>c && b+c>a && c+a>b){
        if(a==b&&b==c&&c==a){
            System.out.println("equilateral triangle");
        }
        else if((a==b)||(b==c)||(c==a)){
            System.out.println("isosceles triangle");
        }
        else{
            System.out.println("scalene triangle");
        }
     }
     else{
        System.out.println("invalid triangle");
     }
    }
    
}
