package labassignment_1;
import java.util.Scanner;
public class Grade_calculator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter total no of subjects :");
        int size=scanner.nextInt();
        System.out.println("enter marks in subject :");
        int[] marks=new int[size];
        for(int i=0;i<size;i++){
            marks[i]=scanner.nextInt();
        }
        int totalmarks=0;

        for(int i=0;i<size;i++){
            totalmarks+=marks[i];
        }
        float percentage=totalmarks/size;
        System.out.println("percentage = "+percentage);
        for(int i=0;i<size;i++){
            if(marks[i]>=90){
                System.out.println("A+  ");
            }
            else if(marks[i]>=80){
                System.out.println("A  ");
            }
            else if(marks[i]>=70){
                System.out.println("B  ");
            }
            else if(marks[i]>=60){
                System.out.println("C  ");
            }
            else if(marks[i]>=50){
                System.out.println("D  ");
            }
            else{
                System.out.println("F  ");
            }
            if(marks[i]<40){
                System.out.println("overall fail");
            }
        }
        


        // for(int i=0;i<size;i++){
        //     System.out.print(marks[i]+" ");
        // }
        

    }
    
}
