package studentgrade;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		Calci ob=new Calci();
		ob.std();
		ob.ptr();
		
	}

}
class Calci
{
	Scanner sc=new Scanner(System.in);
	int []mark=new int[5];
	String []str= {"Urdu","English","Maths","Science","Social Science"};
	int i,total;
	int Average;
	void std()
	{
		System.out.println("\tStudent Marks");
	for(i=0;i<mark.length;i++)
	{
		System.out.print(str[i]+":");
		mark[i]=sc.nextInt();
		total=total+mark[i];
	}
	Average=total/5;
	}
	void ptr()
	{
		System.out.println();
		System.out.println();
		System.out.println("\tMark Sheet Detail\n");
		
		for(i=0;i<mark.length;i++)
		{
			System.out.println(str[i]+" : ("+mark[i]+") Out of (100)\n");
		}
		System.out.println("Total Marks:"+total);
		System.out.println("\nAverage Percentage:"+Average);
		if(Average>=90)
		{
		System.out.println("\nA Grade");
		}
		else if(Average>=80) {
			System.out.println("\nB Grade");
		}
		else if(Average>=70) {
			System.out.println("\nC Grade");
		}
		else if(Average>=60) {
			System.out.println("\nD Grade");
		}
		else if(Average>=50)
		{
			System.out.println("\nE Grade");
		}
	}
}
