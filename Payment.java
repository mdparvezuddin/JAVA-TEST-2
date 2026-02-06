abstract class Payment {
    abstract void pay(int amount);
}

class CreditCardPayment extends Payment {
    @Override
    void pay(int amount) {
        System.out.println("Payment Mode: Credit Card");
        System.out.println("Amount Paid: " + amount);
    }
}

class UPIPayment extends Payment {
    @Override
    void pay(int amount) {
        System.out.println("Payment Mode: UPI");
        System.out.println("Amount Paid: " + amount);
    }
}

public class Main {
    public static void main(String[] args) {

        Payment p1 = new CreditCardPayment();
        Payment p2 = new UPIPayment();

        p1.pay(2000);
        p2.pay(1200);
    }
}
