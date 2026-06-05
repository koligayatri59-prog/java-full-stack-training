package Interfaces;

interface Flyable {
    void fly();
}

class Bird implements Flyable {
    public void fly() {
        System.out.println("Bird Flying");
    }
}

class Airplane implements Flyable {
    public void fly() {
        System.out.println("Airplane Flying");
    }
}

class flyabledemo {
    public static void main(String[] args) {
        new Bird().fly();
        new Airplane().fly();
    }
}