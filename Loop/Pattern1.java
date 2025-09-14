package Patterns;

import java.util.Scanner;

public class Ptr1
{
	public static void patterns(int row)
	{
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=row;j++)
			{
				System.out.print("@");
			}
			System.out.println();
		}
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the row");
		int row = sc.nextInt();
		System.out.println("enter the col");
		int col = sc.nextInt();
		patterns(row);

	}

}
