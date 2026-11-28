package Lab_6_interface;


interface Printable {
    void printDetails();
}

interface Showable {
    void showStatus();
}

class Student implements Printable, Showable {
    int rollNo;
    double marks;

    Student(int rollNo, double marks) {
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public void printDetails() {
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Marks: " + marks);
    }

    public void showStatus() {
        if (marks >= 40) {
            System.out.println("Status: Passed");
        } else {
            System.out.println("Status: Failed");
        }
    }
}

public class Task3 {
    public static void main(String[] args) {
        Student s = new Student(101, 85);

        s.printDetails();
        s.showStatus();
    }
}

