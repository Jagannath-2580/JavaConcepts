package stringPrograms;
import java.util.Scanner;
public class CountUpperAndLower 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		int upper=0;
		int lower=0;
		for(int i=0;i<s1.length();i++)
		{
			if(s1.charAt(i)>='A' && s1.charAt(i)<='Z')
			{
				upper++;
			}
			else
			{
				lower++;
			}
		}
		System.out.println("total number of upper case character are "+upper);
		System.out.println("total number of lower case character are "+lower);
	}
}
