package bank_Account_Simulation;

public class Main 
{
	 public static void main(String[] args) 
	 {

		 	System.out.println("Create a Bank Account object (A/c No. 56456858934) with initial balance of 1500 Rs:");
	        BankAccount Accno = new BankAccount("56456858934", 1500);

	        System.out.println("Deposit 1000 Rs into account 56456858934:");
	        Accno.deposit(1000);
	       
	        System.out.println("New balance after depositing 1000 Rs: " + Accno.getBalance());
	        System.out.println("Withdraw 600 Rs from account 56456858934:");
	       
	        Accno.withdraw(600);
	        
	        System.out.println("New balance after withdrawing 600 Rs: " + Accno.getBalance());

	       
	        System.out.println("\nCreate a SavingsAccount object (A/c No. 34237865157) with initial balance of 450 Rs:");
	       
	        SavingAccount Accno1 = new SavingAccount("34237865157", 450);

	        Accno1.withdraw(300);
	        
	        System.out.println("Balance after trying to withdraw 300 Rs: " + Accno1.getBalance());
	        
	        System.out.println("\nCreate a SavingsAccount object (A/c No. 67431290764) with initial balance of 500 Rs:");

	        SavingAccount Accno2 = new SavingAccount("67431290764", 500);
	        System.out.println("Try to withdraw 500 Rs from Accno2!");
	        
	        Accno2.withdraw(500);
	        
	        System.out.println("Balance after trying to withdraw 500 Rs: " + Accno2.getBalance());
	    }
	} 


