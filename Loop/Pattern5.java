package Patterns;

public class Ptr5 
{
	public static void patterns(int row)
	{
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=row;j++)
			{
				if(i==2 && j==2)
					System.out.print("@");
				else if(i==row && j==(row-1))
					System.out.print("!");
				else
					System.out.print("*");
			}
			System.out.println();
		}
	}
	public static void main(String[] args)
	{
		int row = 20;
		patterns(row);
	}
}
