package stringPrograms;
import java.util.Scanner;
public class SubStrings 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		for(int i=0;i<s1.length();i++)
		{
			for(int j=0;j<s1.length()-i;j++)
			{
				for(int k=i;k<=i+j;k++)
				{
					System.out.print(s1.charAt(k)+" ");
				}
				System.out.println();
			}
		}		
	}
}
