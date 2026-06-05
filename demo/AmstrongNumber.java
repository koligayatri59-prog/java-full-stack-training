package demo;

public class AmstrongNumber {
	    public static void main(String[] args) {
	        int num = 153, sum = 0, temp = num;

	        while (temp > 0) {
	            int digit = temp % 10;
	            sum = sum + (digit * digit * digit);
	            temp = temp / 10;
	        }

	        if (sum == num)
	            System.out.println("Armstrong Number");
	        else
	            System.out.println("Not Armstrong Number");
	    }
	}

