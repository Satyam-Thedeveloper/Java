package Lab_5_inheritence;


class Vehicle {
    int speed;

    Vehicle(int speed) {
        this.speed = speed;
    }

    void display() {
        System.out.println("Speed: " + speed);
    }
}

class Car extends Vehicle {
    int gears;

    Car(int speed, int gears) {
        super(speed);
        this.gears = gears;
    }

    void displayCar() {
        super.display();
        System.out.println("Gears: " + gears);
    }
}

public class Problem8 {
    public static void main(String[] args) {
        Car c = new Car(120, 5);
        c.displayCar();
    }
}

