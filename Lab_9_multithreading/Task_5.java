package Lab_9_multithreading;


class Counter {

    int count = 0;

    void increment() {
        count++;
    }
}

public class Task_5 {
    public static void main(String[] args) {

        Counter c = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 1000000; i++) {
                c.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 1000000; i++) {
                c.increment();
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Final Counter: " + c.count);
        System.out.println("Expected Counter: 2000000");
    }
}

