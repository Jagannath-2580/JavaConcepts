//package stringPrograms;
import java.util.Scanner;
public class SubString2 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		for(int i=0;i<s1.length();i++)
		{
			for(int j=i;j<s1.length();j++)
			{
				for(int k=i;k<=j;k++)
				{
					System.out.print(s1.charAt(k));
				}
				System.out.println();
			}
		}
	}
}
