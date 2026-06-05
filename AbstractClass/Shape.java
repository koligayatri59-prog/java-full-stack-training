package AbstractClass;


	abstract class Shape {
	    abstract void calculateArea();
	}

	class Circle extends Shape {
	    void calculateArea() {
	        System.out.println(3.14 * 5 * 5);
	    }
	}

	class Rectangle extends Shape {
	    void calculateArea() {
	        System.out.println(5 * 4);
	    }
	
	    public static void main(String[] args) {
	        new Circle().calculateArea();
	        new Rectangle().calculateArea();
	    }
	}

