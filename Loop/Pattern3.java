package Patterns;

import java.util.Scanner;

public class Ptr3 
{
	public static void patterns(int row)
	{
		for(int i=row;i>=1;i--)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int row = sc.nextInt();
		patterns(row);
	}

}
