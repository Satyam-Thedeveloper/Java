package Project.service;

import Project.model.Student;

public class StudentService {

    public void displayDetails(Student s) {

        System.out.println("Roll Number: " + s.getRollNo());

        System.out.println("Name: " + s.getName());

        System.out.println("Marks: " + s.getMarks());

        if (s.getMarks() >= 40) {
            System.out.println("Result: Passed");
        }
        else {
            System.out.println("Result: Failed");
        }
    }
}

