package stringPrograms;
import java.util.Scanner;
public class OccuranceOfACharacter 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		System.out.println("enter a character");
		char ch=sc.next().charAt(0);
		int count=0;
		for(int i=0;i<s1.length();i++)
		{
			if(s1.charAt(i)==ch)
			{
				count++;
			}
		}
		System.out.println(ch+" occure "+count+" times");
	}
}
