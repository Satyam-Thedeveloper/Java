package Lab_5_inheritence;


class Animal {
    int age;

    void displayAnimal() {
        System.out.println("Animal Age: " + age);
    }
}

class Dog extends Animal {
    int breedCode;

    void displayDog() {
        System.out.println("Breed Code: " + breedCode);
    }
}

public class Problem2 {
    public static void main(String[] args) {
        Dog d = new Dog();

        d.age = 5;
        d.breedCode = 101;

        d.displayAnimal();
        d.displayDog();
    }
}

