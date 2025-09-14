//package stringPrograms;
import java.util.Scanner;
public class FetchFirstAndLast 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		String s2="";
		for(int i=0;i<s1.length();i++)
		{
			if(i==0 || i==s1.length()-1)
			{
				s2=s2+s1.charAt(i);
			}
		}
		System.out.println(s2);
	}	
}
