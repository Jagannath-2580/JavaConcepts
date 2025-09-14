package stringPrograms;
import java.util.Scanner;
public class RemoveFirstAndLastSpace2 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		int start=0;
		int end=s1.length()-1;
		for(int i=0;i<s1.length();i++)
		{
			if(s1.charAt(start)==' ')
			{
				start++;
			}
			if(s1.charAt(end)==' ')
			{
				end--;
			}
		}
		for(int i=start;i<=end;i++)
		{
			System.out.print(s1.charAt(i));
		}
	}
}
