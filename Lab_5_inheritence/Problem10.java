package Lab_5_inheritence;


class Employee {
    double basicSalary;

    Employee(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

class Manager extends Employee {
    Manager(double basicSalary) {
        super(basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.20);
    }
}

class Developer extends Employee {
    Developer(double basicSalary) {
        super(basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.10);
    }
}

public class Problem10 {
    public static void main(String[] args) {
        Manager m = new Manager(50000);
        Developer d = new Developer(40000);

        System.out.println("Manager Salary: " +
                           m.calculateSalary());

        System.out.println("Developer Salary: " +
                           d.calculateSalary());
    }
}

