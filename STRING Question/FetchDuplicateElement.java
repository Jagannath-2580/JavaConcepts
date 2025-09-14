package stringPrograms;
import java.util.Scanner;
public class FetchDuplicateElement 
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
			int count=1;
			if(s2.indexOf(ch)==-1)
			{
				for(int j=i+1;j<s1.length();j++)
				{
					if(s1.charAt(j)==ch)
					{
						count++;
					}						
				}
				if(count>=2)
				{
					System.out.println(ch+"="+count);
					s2=s2+ch;
				}
			}
		}
	}
}
