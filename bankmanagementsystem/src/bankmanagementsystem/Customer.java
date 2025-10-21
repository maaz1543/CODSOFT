package bankmanagementsystem;

import java.util.Scanner;

public class Customer extends Credit{
	 Scanner ob=new Scanner(System.in);
	String acname,acno,email,ifsc,acmb,dob,acgn,acad;
	public void put() {
		 System.out.println("Account name");
		 acname=ob.nextLine();
		 System.out.println("Mobile No (As per the Aadhar Card)");
		 acmb=ob.nextLine(); 
		 System.out.println("Date of Birth");
		 dob=ob.nextLine();
		 System.out.println("Gender(Male or Female)");
		 acgn=ob.nextLine();
		 System.out.println("Aadhar No.");
		 acad=ob.nextLine();
		 System.out.println("Email Id");
		 email=ob.nextLine();
		 System.out.println("Account number ");
		 acno=ob.nextLine();
		 System.out.println("IFSC Code");
		 ifsc=ob.nextLine();
	}

}
