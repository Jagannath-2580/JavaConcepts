package stringPrograms;
import java.util.Scanner;
public class FrequencyOfSubstring 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		String s2[]=s1.split(" ");
		for(int i=0;i<s2.length;i++)
		{
			int count=1;
			for(int j=i+1;j<s2.length;j++)
			{
				if(s2[i].equals(s2[j]) && s2[i]!=" ")
				{
					count++;
					s2[j]=" ";
				}
			}
			if(count>=1 && s2[i]!=" ")
			{
				System.out.println(s2[i]+"="+count);
			}
		}
	}
}
