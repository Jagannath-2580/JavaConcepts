package stringPrograms;
import java.util.Scanner;
public class PanagramString 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		boolean flag=true;
		for(char ch='a';ch<='z';ch++)
		{
			if(s1.indexOf(ch)==-1)
			{
				flag=false;
				break;
			}
		}
		if(flag==true)
		{
			System.out.println("panagram");
		}
		else
		{
			System.out.println("not a panagram");
		}
	}
}
