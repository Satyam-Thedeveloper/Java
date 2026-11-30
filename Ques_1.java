
public class Ques_1 {

    static class Person {
        String name;
        int age;

        Person(String n, int a) {
            name = n;
            age = a;
        }
    }
    static class Student extends Person {
        int roll_no;
        int m1;
        int m2;
        int m3;

        Student(String n, int a, int r, int m_1, int m_2, int m_3) {
            super(n, a);
            roll_no = r;
            m1 = m_1;
            m2 = m_2;
            m3 = m_3;
        }

        void display_detail() {
            System.out.println("Name : " + name);
            System.out.println("Roll_no : " + roll_no);
            System.out.println("Age : " + age);
            System.out.println("Mark1 : " + m1);
            System.out.println("Mark2 : " + m2);
            System.out.println("Mark3 : " + m3);
        }

        void status() {
            if (m1 < 40)
                System.out.println("Fails in subject 1");
            else
                System.out.println("Pass in subject 1");

            if (m2 < 40)
                System.out.println("Fails in subject 2");
            else
                System.out.println("Pass in subject 2");

            if (m3 < 40)
                System.out.println("Fails in subject 3");
            else
                System.out.println("Pass in subject 3");
        }

        int total() {
            return m1 + m2 + m3;
        }

        double percentage() {
            return total() / 3.0;
        }
    }

    public static void main(String[] args) {

        Student arr[] = new Student[5];

        arr[0] = new Student("s_1", 20, 1, 60, 70, 30);
        arr[1] = new Student("s_2", 21, 2, 50, 75, 90);
        arr[2] = new Student("s_3", 22, 3, 40, 30, 80);
        arr[3] = new Student("s_4", 20, 4, 60, 75, 55);
        arr[4] = new Student("s_5", 21, 5, 65, 70, 50);

        double max = 0;
        int index = 0;

        for (int i = 0; i < 5; i++) {

            System.out.println("\nStudent " + (i + 1));

            arr[i].display_detail();
            arr[i].status();

            if (arr[i].percentage() > max) {
                max = arr[i].percentage();
                index = i;
            }
        }
        
        System.out.println(arr[index].name+" has highest percentage");
    }
}
