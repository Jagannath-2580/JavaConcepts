package stringPrograms;
import java.util.Scanner;
public class FirstHalf_SecondHalf 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		String s2="";
		for(int i=0;i<s1.length();i++)
		{
			if(i<s1.length()/2)
			{
				if(s1.charAt(i)>='A' && s1.charAt(i)<='Z')
				{
					s2=s2+(char)(s1.charAt(i)+32);
				}
				else
				{
					s2=s2+s1.charAt(i);
				}
			}
			else
			{
				if(s1.charAt(i)>='a' && s1.charAt(i)<='z')
				{
					s2=s2+(char)(s1.charAt(i)-32);
				}
				else
				{
					s2=s2+s1.charAt(i);
				}
			}
		}
		System.out.println(s2);
	}
}
