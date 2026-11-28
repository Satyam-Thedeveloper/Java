package Lab_9_multithreading;


class MyThread extends Thread {

    public void run() {
        System.out.println("Thread Name: " + getName());
        System.out.println("Thread Priority: " + getPriority());

        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class Task_4 {
    public static void main(String[] args) {

        MyThread t1 = new MyThread();

        t1.setName("My Java Thread");
        t1.setPriority(7);

        System.out.println("Before start:");
        System.out.println("Is Alive: " + t1.isAlive());
        System.out.println("State: " + t1.getState());

        t1.start();

        System.out.println("\nAfter start:");
        System.out.println("Is Alive: " + t1.isAlive());
        System.out.println("State: " + t1.getState());

        try {
            t1.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nAfter completion:");
        System.out.println("Is Alive: " + t1.isAlive());
        System.out.println("State: " + t1.getState());
    }
}
