package Lab_5_inheritence;

class Person {
    int age;
    char gender;

    void displayPerson() {
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }
}

class Student extends Person {
    int rollNo;
    double marks;

    void displayStudent() {
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Marks: " + marks);
    }
}

public class Problem1 {
    public static void main(String[] args) {
        Student s = new Student();

        s.age = 20;
        s.gender = 'M';
        s.rollNo = 101;
        s.marks = 89.5;

        s.displayPerson();
        s.displayStudent();
    }
}

