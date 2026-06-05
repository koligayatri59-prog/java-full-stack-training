package Interfaces;

interface Payment {
    void makePayment();
}

class CreditCardPayment implements Payment {
    public void makePayment() {
        System.out.println("Credit Card Payment");
    }
}

class UPIPayment implements Payment {
    public void makePayment() {
        System.out.println("UPI Payment");
    }
}
    public class PaymentDemo {
    public static void main(String[] args) {
        new CreditCardPayment ().makePayment();
        new UPIPayment().makePayment();
    }
}