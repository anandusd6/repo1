package pack1;

public class BankAccount {
// Instance variables
	    int accountNumber;
	    String holderName;
	    double balance;
	    
	    // Parameterized constructor
	    BankAccount(int accountNumber, String holderName, double balance) {
	        this.accountNumber = accountNumber;
	        this.holderName = holderName;
	        this.balance = balance;
	    }
	    
	    //DepositMethod
	    void deposit(double amount) {
	    	balance =amount + balance;
	    	
	    }
	    //WithdrawMethod
	    void withdraw(double amount) {
	    	if(balance>=amount) {
	    		balance =balance - amount;
	    	}
	    	else {
	    		System.out.println("Insuffient Balance");
	    	}    		
	    	}
	    //DisplayAccount

	    	public void displayAccount() {
	    		System.out.println("Account Number : "+accountNumber);
	    		System.out.println("Holder Name : "+holderName);
	    		System.out.println("Current Balance : "+balance);
	    }
	    //MainMethod
	    	public static void main(String [] args) {
	    		BankAccount bank = new BankAccount(123,"AKD",7000);
	    		bank.deposit(2000);
	    		bank.withdraw(4000);
	    		bank.displayAccount();
	    		
	    		System.out.println();
	    		
	    		BankAccount bank1 = new BankAccount(123000,"AKD2",10000);
	    		bank1.deposit(2000);
	    		bank1.withdraw(4000);
	    		bank1.displayAccount();
	    		
	    		
	    		
	    	}
	    	
	    
	    /*public void getDeposits() {
	    	System.out.println(accountNumber);
	    	System.out.println(holderName);
	    	System.out.println(balance);
	    	
	    }*/
	    

	}
	


