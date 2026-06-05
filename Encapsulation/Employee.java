package Encapsulation;

public class Employee {
	
	    private int empId;
	    private String name;
	    private double salary;

	    public void setData(int id, String n, double sal) {
	        empId = id;
	        name = n;
	        salary = sal;
	    }

	    public void display() {
	        System.out.println(empId);
	        System.out.println(name);
	        System.out.println(salary);
	    }
	

	    public static void main(String[] args) {
	        Employee e = new Employee();
	        e.setData(1, "John", 50000);
	        e.display();
	    }
	}

