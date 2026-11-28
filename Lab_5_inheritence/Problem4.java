package Lab_5_inheritence;


class Vehicle {
    int speed;

    void displayVehicle() {
        System.out.println("Speed: " + speed);
    }
}

class Car extends Vehicle {
    int gears;

    void displayCar() {
        displayVehicle();
        System.out.println("Gears: " + gears);
    }
}

class Bike extends Vehicle {
    int engineCapacity;

    void displayBike() {
        displayVehicle();
        System.out.println("Engine Capacity: " + engineCapacity);
    }
}

class Bus extends Vehicle {
    int seats;

    void displayBus() {
        displayVehicle();
        System.out.println("Seats: " + seats);
    }
}

public class Problem4 {
    public static void main(String[] args) {
        Car c = new Car();
        c.speed = 120;
        c.gears = 5;

        Bike b = new Bike();
        b.speed = 100;
        b.engineCapacity = 150;

        Bus bus = new Bus();
        bus.speed = 80;
        bus.seats = 50;

        System.out.println("Car Details:");
        c.displayCar();

        System.out.println("\nBike Details:");
        b.displayBike();

        System.out.println("\nBus Details:");
        bus.displayBus();
    }
}
