package Lab_9_multithreading;
class EvenThread extends Thread {

    public void run() {
        try {
            for (int i = 2; i <= 10; i += 2) {
                System.out.println("Even: " + i);
                Thread.sleep(500);
            }
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class OddThread extends Thread {

    public void run() {
        try {
            for (int i = 1; i <= 9; i += 2) {
                System.out.println("Odd: " + i);
                Thread.sleep(500);
            }
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class Task_3 {
    public static void main(String[] args) {

        EvenThread t1 = new EvenThread();
        OddThread t2 = new OddThread();

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Both threads completed");
    }
}
