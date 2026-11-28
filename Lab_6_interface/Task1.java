package Lab_6_interface;

interface Printable {
    void print();
}

class Report implements Printable {
    public void print() {
        System.out.println("Printing report");
    }
}

public class Task1 {
    public static void main(String[] args) {
        Report r = new Report();
        r.print();
    }
}

