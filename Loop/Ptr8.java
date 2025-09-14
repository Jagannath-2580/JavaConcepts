//package Patterns;

public class Ptr8
{
	public static void patterns(int row)
	{
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=row;j++)
			{
				if(i==row || j==row || (i+j)==(row+1))
					System.out.print("*");
				else
					System.out.print(" ");
			}
			System.out.println();
		}
	}
	public static void main(String[] args) 
	{
		int row = 8;
		if(row%2==0)
			row+=1;
		patterns(row);
	}
}
