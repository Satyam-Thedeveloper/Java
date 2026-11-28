package Lab_5_inheritence;


class Person {
    int age;

    Person(int age) {
        this.age = age;
        System.out.println("Person Constructor Called");
    }
}

class Student extends Person {
    int rollNo;

    Student(int age, int rollNo) {
        super(age);
        this.rollNo = rollNo;
        System.out.println("Student Constructor Called");
    }

    void display() {
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNo);
    }
}

public class Problem6 {
    public static void main(String[] args) {
        Student s = new Student(20, 101);
        s.display();
    }
}

