package geometry;


import geometry.Rectangle;
import geometry.Circle;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter length");
        int length=sc.nextInt();
        System.out.println("enter width");
        int width=sc.nextInt();
        Rectangle r = new Rectangle(length, width);

        Circle c = new Circle(7);

        System.out.println("Rectangle Area: " +
                           r.calculateArea());

        System.out.println("Circle Area: " +
                           c.calculateArea());
    }
}

