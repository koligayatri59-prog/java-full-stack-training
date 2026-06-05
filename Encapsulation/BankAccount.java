package Encapsulation;

public class BankAccount {
	
	    private double balance = 1000;

	    public void deposit(double amount) {
	        balance += amount;
	    }

	    public void withdraw(double amount) {
	        balance -= amount;
	    }

	    public void showBalance() {
	        System.out.println("Balance = " + balance);
	    }
	

	
	    public static void main(String[] args) {
	        BankAccount b = new BankAccount();
	        b.deposit(500);
	        b.withdraw(200);
	        b.showBalance();
	    }
	}

