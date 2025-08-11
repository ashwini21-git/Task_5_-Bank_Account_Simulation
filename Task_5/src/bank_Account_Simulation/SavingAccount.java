package bank_Account_Simulation;

public class SavingAccount extends BankAccount
{
	public SavingAccount(String accountNumber, double balance) 
	{
        super(accountNumber, balance);
    }
    @Override
    public void withdraw(double amount) 
    {
        if (getBalance() - amount < 100)
        {
            System.out.println("Minimum balance of 100 Rs required!");
        } 
        else 
        {
            super.withdraw(amount);
        }
    }

}
