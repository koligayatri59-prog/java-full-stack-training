package AbstractClass;
abstract class Bank {
    abstract void interest();
}

class SBI extends Bank {
    void interest() {
        System.out.println("SBI Interest = 6%");
    }
}

class HDFC extends Bank {
    void interest() {
        System.out.println("HDFC Interest = 7%");
    }
}

class ICICI extends Bank {
    void interest() {
        System.out.println("ICICI Interest = 6.5%");
    }
}

class BankInterestDemo {
    public static void main(String[] args) {
        new SBI().interest();
        new HDFC().interest();
        new ICICI().interest();
    }
}
