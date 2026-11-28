package Lab_6_interface;


interface Switchable {
    void turnOn();
    void turnOff();
}

class Fan implements Switchable {
    public void turnOn() {
        System.out.println("Fan is turned ON");
    }

    public void turnOff() {
        System.out.println("Fan is turned OFF");
    }
}

class Light implements Switchable {
    public void turnOn() {
        System.out.println("Light is turned ON");
    }

    public void turnOff() {
        System.out.println("Light is turned OFF");
    }
}

public class Task5 {
    public static void main(String[] args) {
        Fan f = new Fan();
        Light l = new Light();

        f.turnOn();
        f.turnOff();

        System.out.println();

        l.turnOn();
        l.turnOff();
    }
}

