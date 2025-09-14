package Patterns;

public class Ptr6
{
	public static void patterns(int row)
	{
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=row;j++)
			{
				if(i==1 || i==row || j==1 || j==row)
					System.out.print("*");
				else
					System.out.print(" ");
			}
			System.out.println();
		}
	}
	public static void main(String[] args) 
	{
		int row = 5;
		patterns(row);
	}

}
