package Patterns;

public class Ptr14 
{
	public static void patterns(int row)
	{
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=row-i;j++)
				System.out.print("  ");
			
			for(int j=1;j<=(i*2)-1;j++)
				System.out.print(" * ");
			System.out.println();
		}
		for(int i=row-1;i>=1;i--)
		{
			for(int j=1;j<=row-i;j++)
				System.out.print("  ");
			
			for(int j=1;j<=(i*2)-1;j++)
				System.out.print(" * ");
			System.out.println();
		}
	}
	public static void main(String[] args)
	{
		int row = 7;
		if(row%2==0)
			row+=1;
		patterns(row);
	}

}
