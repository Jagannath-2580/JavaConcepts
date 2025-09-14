package stringPrograms;
import java.util.Scanner;
public class EvenIndexSeparatedByComma 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		for(int i=0;i<s1.length();i++)
		{
			if(i%2==0)
			{
				if(i==s1.length()-1 || i==s1.length()-2)
				{
					System.out.print(s1.charAt(i));
				}
				else
				{
					System.out.print(s1.charAt(i)+",");
				}
			}
		}
	}
}
