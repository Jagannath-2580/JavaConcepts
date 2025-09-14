package stringPrograms;
import java.util.Scanner;
public class StringStartsWithVowel 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		int count=0;
		if(s1.charAt(0)!=' ') 
		{
			if(s1.charAt(0)=='a' || s1.charAt(0)=='e' || s1.charAt(0)=='i' 
						|| s1.charAt(0)=='o' || s1.charAt(0)=='u')
			{
				count++;
			}
		}
		for(int i=1;i<s1.length();i++)
		{
			if(s1.charAt(i)==' ')
			{
				if(s1.charAt(i+1)=='a' || s1.charAt(i+1)=='e' || s1.charAt(i+1)=='i' 
						|| s1.charAt(i+1)=='o' || s1.charAt(i+1)=='u')
				{
					count++;
				}
			}
		}
		System.out.println(count);
	}
}
