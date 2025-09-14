package stringPrograms;
import java.util.Scanner;
public class Test6 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		System.out.println("string found");
		String s2=sc.next();
		char ch1[]=s1.toCharArray();
		char ch2=ch1[ch1.length-1];
		for(int i=ch1.length-2;i>=0;i--)
		{
			ch1[i+1]=ch1[i];
			
		}
		ch1[0]=ch2;
		System.out.println(ch1);
	}
}
