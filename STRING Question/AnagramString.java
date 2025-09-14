package stringPrograms;
import java.util.Arrays;
import java.util.Scanner;
public class AnagramString 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter string1");
		String s1=sc.next();
		System.out.println("enter string2");
		String s2=sc.next();
		char ch1[]=s1.toCharArray();
		char ch2[]=s2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		boolean flag=true;
		if(ch1.length==ch2.length)
		{
			for(int i=0;i<ch1.length;i++)
			{
				if(ch1[i]!=ch2[i])
				{
					flag=false;
					break;
				}
			}
			if(flag==true)
			{
				System.out.println("anagram");
			}
			else
			{
				System.out.println("not a anagram");
			}
		}
		else
		{
			System.out.println("both length are not same");
		}
	}
}
