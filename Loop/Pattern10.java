package Patterns;

public class Ptr10
{
	public static void patterns(int row)
	{
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=row;j++)
			{
				if(i==j || (i+j)==(row+1) || i==1 || i==row || j==1 || j==row)
					System.out.print(" *");
				else
					System.out.print("   ");
			}
			System.out.println();
		}
	}
	public static void main(String[] args) 
	{
		int row  = 9;
		if(row%2==0)
			row+=1;
		patterns(row);

	}

}
