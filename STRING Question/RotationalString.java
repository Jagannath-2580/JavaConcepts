package stringPrograms;
import java.util.Scanner;
public class RotationalString 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		System.out.println("string found");
		String s2=sc.next();
		int a=0;
		while(a<s1.length())
		{
			char ch1[]=s1.toCharArray();
			char ch2=ch1[ch1.length-1];
			String s3="";
			for(int i=ch1.length-2;i>=0;i--)
			{
				s3=ch1[i]+s3;
			}
			s3=ch2+s3;
			if(s3.equals(s2))
			{
				System.out.println("found");
				System.exit(0);
			}
			a++;
			s1=s3;
		}
		System.out.println("not found");
	}
}
