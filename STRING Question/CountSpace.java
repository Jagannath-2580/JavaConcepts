
import java.util.Scanner;
public class CountSpace 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		int count=0;
		for(int i=0;i<s1.length();i++)
		{
			if(s1.charAt(i)==' ')
			{
				count++;
			}
		}
		System.out.println("total number of spaces in the given string are "+count);
	}
}
