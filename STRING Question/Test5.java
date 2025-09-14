package stringPrograms;
import java.util.Scanner;
public class Test5 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		
		int count=0;
		if(s1.charAt(0)!=' ')
		{
			count++;
		}
		for(int i=1;i<s1.length();i++)
		{
			if(s1.charAt(i)==' '&&s1.charAt(i+1)!=' ')
			{
				count++;
			}
		}
		System.out.println(count);
	}
}
