package stringPrograms;
import java.util.Scanner;
public class ReverseOfEachWord1 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		String s2="";
		char ch[]=s1.toCharArray();
		int i=0,j=0;
		while(j<ch.length)
		{
			while(j<ch.length && ch[j]!=' ')
			{
				j++;
			}
			int k=j-1;
			while(k>=i)
			{
				s2=s2+ch[k];
				k--;
			}
			if(j<ch.length)
			{
				s2=s2+" ";
			}
			j++;
			i=j;
		}
		System.out.println(s2);
	} 	
}
