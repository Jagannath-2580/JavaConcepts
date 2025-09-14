package stringPrograms;
import java.util.Scanner;
public class VowelsAndConsonants 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		for(int i=0;i<s1.length();i++)
		{
			if(s1.charAt(i)!=' ')
			{
				if(s1.charAt(i)=='a' || s1.charAt(i)=='e' ||
						s1.charAt(i)=='i' || s1.charAt(i)=='o' || s1.charAt(i)=='u')
				{
					System.out.println(s1.charAt(i)+" is a vowel");
				}
				else
				{
					System.out.println(s1.charAt(i)+" is a consonant");
				}
			}
		}
	}
}
