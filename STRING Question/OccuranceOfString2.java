package stringPrograms;
import java.util.Scanner;
public class OccuranceOfString2 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		String s2="";
		while(s1.length()>0)
		{
			char ch=s1.charAt(0);
			s2=s1.replace(ch+"","");
			int count=s1.length()-s2.length();
			System.out.println(ch+"="+count);
			s1=s2;
		}
	}
}
