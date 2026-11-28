package Project.app;

import Project.model.Student;
import Project.service.StudentService;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Rahul", 85);

        Student s2 = new Student(102, "Aman", 32);

        StudentService service = new StudentService();

        System.out.println("Student 1 Details:");

        service.displayDetails(s1);

        System.out.println();

        System.out.println("Student 2 Details:");

        service.displayDetails(s2);
    }
}
