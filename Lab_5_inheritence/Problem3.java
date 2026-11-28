package Lab_5_inheritence;


class Person {
    int age;
}

class Employee extends Person {
    int empId;
    double salary;
}

class Manager extends Employee {
    int teamSize;

    void display() {
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + empId);
        System.out.println("Salary: " + salary);
        System.out.println("Team Size: " + teamSize);
    }
}

public class Problem3 {
    public static void main(String[] args) {
        Manager m = new Manager();

        m.age = 35;
        m.empId = 1001;
        m.salary = 75000;
        m.teamSize = 10;

        m.display();
    }
}

