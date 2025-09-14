package stringPrograms;
import java.util.Scanner;
public class PallindromeString2 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		char ch[]=s1.toCharArray();
		boolean flag=true;
		int i=0;
		int j=ch.length-1;
		while(i<j)
		{
			if(ch[i]!=ch[j])
			{
				flag=false;
				break;
			}
			i++;
			j--;
		}
		if(flag==true)
		{
			System.out.println("pallindrome");
		}
		else
		{
			System.out.println("not a pallindrome");
		}
	}
}
