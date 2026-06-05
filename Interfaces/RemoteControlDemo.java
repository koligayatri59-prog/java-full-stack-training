package Interfaces;

interface RemoteControl {
    void turnOn();
}

class TV implements RemoteControl {
    public void turnOn() {
        System.out.println("TV ON");
    }
}

class AirConditioner implements RemoteControl {
    public void turnOn() {
        System.out.println("AC ON");
    }
}

class RemoteControlDemo {
    public static void main(String[] args) {
        new TV().turnOn();
        new AirConditioner().turnOn();
    }
}