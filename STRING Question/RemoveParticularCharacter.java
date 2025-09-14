package stringPrograms;
import java.util.Scanner;
public class RemoveParticularCharacter 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		String s2="";
		System.out.println("enter a character");
		char ch=sc.next().charAt(0);
		for(int i=0;i<s1.length();i++)
		{
			if(s1.charAt(i)==ch)
			{
				continue;
			}
			else
			{
				s2=s2+s1.charAt(i);
			}
		}
		System.out.println(s2);
	}
}
