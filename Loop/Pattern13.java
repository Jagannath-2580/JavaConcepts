package Patterns;

public class Ptr13
{
	public static void  patterns(int row)
	{
		for(int i=row;i>=1;i--)
		{
			for(int j=1;j<=row-i;j++)
				System.out.print(" ");
			
			for(int j=1;j<=(i*2)-1;j++)
				System.out.print("*");
			System.out.println();
		}
	}
	public static void main(String[] args)
	{
		int row = 5;
		if(row%2==0)
			row+=1;
		patterns(row);
	}
}
