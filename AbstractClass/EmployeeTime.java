package AbstractClass;

	abstract class EmployeeTime {
	    abstract void calculateSalary();
	}

	class FullTimeEmployee extends EmployeeTime {
	    void calculateSalary() {
	        System.out.println("Salary = 50000");
	    }
	}

	class PartTimeEmployee extends EmployeeTime {
	    void calculateSalary() {
	        System.out.println("Salary = 15000");
	    }
	
	}
	class Time{
	    public static void main(String[] args) {
	        new FullTimeEmployee().calculateSalary();
	        new PartTimeEmployee().calculateSalary();
	    }
	}
