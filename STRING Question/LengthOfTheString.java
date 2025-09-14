package stringPrograms;
import java.util.Scanner;
public class LengthOfTheString 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		char ch[]=s1.toCharArray();
		int count=0;
		for(char c:ch)
		{
			count++;
		}
		System.out.println(count);
	}
}
