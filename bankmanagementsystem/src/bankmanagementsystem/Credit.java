package bankmanagementsystem;

import java.util.Scanner;

public class Credit extends Debit{
	Scanner ob1=new Scanner(System.in);
	
int cr;
public int putcredit() 
{
	System.out.println("put the amount wish to credit");
	cr=ob1.nextInt();
	return cr;
}
}
