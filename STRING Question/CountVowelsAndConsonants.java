package stringPrograms;
import java.util.Scanner;
public class CountVowelsAndConsonants 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		int vow=0;
		int con=0;
		for(int i=0;i<s1.length();i++)
		{
			if(s1.charAt(i)=='a' || s1.charAt(i)=='e' ||
					s1.charAt(i)=='i' || s1.charAt(i)=='o' || s1.charAt(i)=='u')
			{
				vow++;
			}
			else
			{
				con++;
			}
		}
		System.out.println("total number of vowels present in the given string is "+vow);
		System.out.println("total number of consonants present in the given string is "+con);
	}
}
