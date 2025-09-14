package stringPrograms;
import java.util.Scanner;
public class CountWordsInTheGivenString 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		char ch[]=s1.toCharArray();
		int count=0;
		if(ch[0]!=' ')
		{
			count++;
		}
		for(int i=1;i<ch.length;i++)
		{
			if(ch[i]==' '&&ch[i+1]!=' ')
			{
				count++;
			}
		}
		System.out.println(count);
	}
}
