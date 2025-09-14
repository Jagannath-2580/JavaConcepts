package stringPrograms;
import java.util.Scanner;
public class RemoveDuplicate 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		String s2="";
		for(int i=0;i<s1.length();i++)
		{
			char ch=s1.charAt(i);
			if(s2.indexOf(ch)==-1)
			{
				int count=1;
				for(int j=i+1;j<s1.length();j++)
				{
					if(ch==s1.charAt(j))
					{
						count++;
					}
				}
				if(count>=1)
				{
					s2=s2+ch;
				}
			}
		}
		System.out.println(s2);
	}
}
