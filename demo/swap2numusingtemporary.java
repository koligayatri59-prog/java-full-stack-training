package demo;

public class swap2numusingtemporary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int first = 10;
		        int second = 20;

		        System.out.println("Before Swap:");
		        System.out.println("First: " + first + ", Second: " + second);

		        // 1. Copy the value of 'first' into the temporary variable
		        int temp = first;

		        // 2. Assign the value of 'second' to 'first'
		        first = second;

		        // 3. Assign the saved value in 'temp' to 'second'
		        second = temp;

		        System.out.println("\nAfter Swap:");
		        System.out.println("First: " + first + ", Second: " + second);
		    }
		

	}


