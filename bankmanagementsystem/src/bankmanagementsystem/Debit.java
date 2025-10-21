package bankmanagementsystem;

import java.util.Scanner;

public class Debit extends Balance {
	Scanner o=new Scanner(System.in);
	int cr,dbt,dbtam;
 public int putdbt(int cr)
	{
		this.cr=cr;
		System.out.println("Get Amount From Ur Account");
		dbt=o.nextInt();
		dbtam=this.cr-dbt;
		return dbtam;
	}

}
