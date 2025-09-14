package stringPrograms;
import java.util.Scanner;
public class ReverseOfWordFromLastToFirst 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		String s2="";
		char ch[]=s1.toCharArray();
		int i=ch.length-1;
		int j=ch.length-1;
		while(j>=0)
		{
			while(j>=0 && ch[j]!=' ')
			{
				j--;
			}
			int k=j+1;
			String t="";
			while(k<=i)
			{
				t=t+ch[k];
				k++;
			}
			s2=s2+t;
			if(j>=0)
			{
				s2=s2+" ";
				j--;
				i=j;
			}
		}
		System.out.println(s2);
	}
}
