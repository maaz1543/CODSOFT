package bankmanagement;

import java.util.Scanner;

class Account
{
	String pin;
	double balance;
	public Account(String pin,double balance) {
		this.pin=pin;
		this.balance=balance;
	}
	public boolean checkpin(String userpin)
	{
		return this.pin.equals(userpin);
		}
	public void deposit(double amount)
	{
		balance=balance+amount;
		System.out.println("Deposit: $"+amount);
	}
	public void withdraw(double amount)
	{
		if(amount<=balance)
		{
			balance=balance-amount;
			System.out.println("Withdraw: $ "+amount);
		}
		else {
			System.out.println("insufficiant Bank balance!");
		}
	}
	public void showbalance()
	{
		System.out.println("Current Balance: $ "+balance);
	}
}
public class Atm {
	
	
	public static void main(String[] args) {
		String userpin;
		int select;
		double dt,wt;
		
		Scanner sc =new Scanner(System.in);
		Account user=new Account("1234",5000);
		System.out.println("\t\tATM Interface Project");
System.out.println("Enter the Pin Number");
userpin=sc.nextLine();
if(!user.checkpin(userpin))
{
	System.out.println("Incorrect Pin Exiting.....");
	return;
}
do {
	System.out.println("\n ATM MENU");
	System.out.println("1. View Balance\n2. Deposit\n3. Withdraw\n4. Exit");
	System.out.println("Select the Menu");
	select=sc.nextInt();
	switch(select)
	{
	case 1:
		user.showbalance();
		break;
	case 2:
		System.out.println("Put Your Deposit Amount");
		dt=sc.nextDouble();
		user.deposit(dt);
		break;
	case 3:
		System.out.println("Withdraw Amount:");
		wt=sc.nextDouble();
		user.withdraw(wt);
		break;
	case 4:
		System.out.println("Thank you for visiting :)");
		break;
	default:
		System.out.println("Invalid menu!");
	}}
	while(select!=4);

}
}

