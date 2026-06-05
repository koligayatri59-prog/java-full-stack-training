package demo;
import java.util.Scanner;
public class fact {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter a number: ");
		        int n = sc.nextInt();

		        long factorial = 1;

		        for (int i = 1; i <= n; i++) {
		            factorial = factorial * i;
		        }

		        System.out.println("Factorial of " + n + " is " + factorial);
		    }
	}

