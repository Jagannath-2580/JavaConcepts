package stringPrograms;
import java.util.Scanner;
public class Test3 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		char ch[]=s1.toCharArray();
		if(ch[0]!=' ')
		{
			if(ch[0]>='a' && ch[0]<='z')
			{
				ch[0]=(char)(ch[0]-32);
			}
		}
		for(int i=1;i<ch.length;i++)
		{
			if(ch[i]==' ' && ch[i+1]!=' ')
			{
				if(ch[i+1]>='a' && ch[i+1]<='z')
				{
					ch[i+1]=(char)(ch[i+1]-32);
				}				
			}
		}
		System.out.println(ch);
	}
}
