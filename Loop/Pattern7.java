package Patterns;

public class Ptr7 
{
	public static void patterns(int row)
	{
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=row;j++)
			{
				if(j==1 || i==row || i==j)
					System.out.print("*");
				else
					System.out.print(" ");
			}
			System.out.println();
		}
	}
	public static void main(String[] args) 
	{
		int row = 10;
		patterns(row);
	}
}
