package AbstractClass;

	abstract class Vehicle {
	    abstract void start();
	    abstract void stop();
	}

	class Car extends Vehicle{
	    void start() {
	        System.out.println("Car Started");
	    }

	    void stop() {
	        System.out.println("Car Stopped");
	    }
	

	class Bike extends Vehicle {
	    void start() {
	        System.out.println("Bike Started");
	    }

	    void stop() {
	        System.out.println("Bike Stopped");
	    }
	
	
	
	    public static void main(String[] args) {
	        Car c = new Car();
	        c.start();
	        c.stop();
	    }
	}
	}
