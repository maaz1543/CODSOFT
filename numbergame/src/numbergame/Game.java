package numbergame;
import java.util.Scanner;
public class Game {
	public static void main(String[] args) {
		Game1 ob=new Game1();
		ob.put();	
	}
}
class Game1 
{
	Scanner sc=new Scanner(System.in);
	int rd,gs;
	int i,j,attemps;
	void put()
	{
		attemps=0;
		rd=54;
		System.out.println("\t\t Number Guessing Number");
		System.out.println("Generated a random number within a specified range such as (1 to 100)");
		System.out.println("Enter their guess number for a random number");
		gs=sc.nextInt();
		while(attemps<4)
		{
		if(rd==gs)
		{
			System.out.println("Correct Answer");
			break;
		}
		else if(rd<gs)
		{
			System.out.println("Its too high! try again");
			System.out.println("Enter the guess number");
			gs=sc.nextInt();
			attemps=attemps+1;
			
			if(attemps==4)
		{
			System.out.println("You have play morethan 5 times! Try After Sometime");
			break;
		}
		}
		else if(rd>gs)
		{
			System.out.println("Its too low! try again");
			System.out.println("Enter the guess number");
			gs=sc.nextInt();
			attemps=attemps+1;
		if(attemps==4)
		{
			System.out.println("You have play morethan 5 times! Try After Sometimes");
			break;
		}
		}
		}
	}
}