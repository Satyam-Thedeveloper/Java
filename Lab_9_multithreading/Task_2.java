package Lab_9_multithreading;

class MessageTask implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(
                Thread.currentThread().getName() + ": Hello Java " + i
            );
        }
    }
}

public class Task_2 {
    public static void main(String[] args) {

        MessageTask obj = new MessageTask();

        Thread t1 = new Thread(obj, "Thread 1");
        Thread t2 = new Thread(obj, "Thread 2");

        t1.start();
        t2.start();
    }
}

