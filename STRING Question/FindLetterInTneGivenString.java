package stringPrograms;
import java.util.Scanner;
public class FindLetterInTneGivenString 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		System.out.println("enter a character");
		char ch=sc.next().charAt(0);
		for(int i=0;i<s1.length();i++)
		{
			if(s1.charAt(i)==ch)
			{
				System.out.println("character is present at position "+(i+1));
			}
		}
	}
}
