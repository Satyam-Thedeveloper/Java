package Lab_6_interface;

interface Shape {
    double calculateArea();
}

class Rectangle implements Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double calculateArea() {
        return length * breadth;
    }
}

class Circle implements Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public double calculateArea() {
        return 3.14159 * radius * radius;
    }
}

public class Task2 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 5);
        Circle c = new Circle(7);

        System.out.println("Rectangle Area: " +
                           r.calculateArea());

        System.out.println("Circle Area: " +
                           c.calculateArea());
    }
}
