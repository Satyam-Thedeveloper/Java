package Lab_5_inheritence;


class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

class Cow extends Animal {
    @Override
    void sound() {
        System.out.println("Cow moos");
    }
}

public class Problem11 {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        Cow cow = new Cow();

        d.sound();
        c.sound();
        cow.sound();
    }
}

