import java.util.Scanner;

class Range_problem 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter number:");
		int x=sc.nextInt();

		if(x>=50 && x<=100) {
			System.out.println("number in the range of 50 & 100");
		}
		else {
			System.out.println("number not in range");
		}
	}
}
