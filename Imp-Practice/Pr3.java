//even & odd problem

import java.util.Scanner;
class Pr3 
{
	public static void main(String[] args) 
	{
		int a;
		System.out.print("Enter number:");
		Scanner r=new Scanner(System.in);
		a=r.nextInt();
		if(a%2==0) {
		  System.out.println("it is even.");
	    }
	
		else {
		  System.out.println("it is odd.");
		}

	}
}
