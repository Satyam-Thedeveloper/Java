package Lab_6_interface;


interface Payment {
    void pay(double amount);
}

class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Payment Type: Cash");
        System.out.println("Amount: " + amount);
    }
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Payment Type: Card");
        System.out.println("Amount: " + amount);
    }
}

public class Task4 {
    public static void main(String[] args) {
        Payment p;

        p = new CashPayment();
        p.pay(1000);

        System.out.println();

        p = new CardPayment();
        p.pay(2500);
    }
}

