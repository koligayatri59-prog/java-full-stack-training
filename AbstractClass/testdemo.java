package AbstractClass;

abstract class Animal {
    abstract void sound();
}

class Dog extends Animal {
    void sound() {
        System.out.println("Bark");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Meow");
    }
}

class testdemo {
    public static void main(String[] args) {
        new Dog().sound();
        new Cat().sound();
    }
}