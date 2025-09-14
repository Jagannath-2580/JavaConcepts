package stringPrograms;
import java.util.Scanner;
public class DistinctWord 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a size");
		int size=sc.nextInt();
		String s1[]=new String[size];
		for(int i=0;i<s1.length;i++)
		{
			s1[i]=sc.next();
		}
		for(int i=0;i<s1.length;i++)
		{
			int count=0;
			for(int j=0;j<s1.length;j++)
			{
				if(s1[i].equals(s1[j]))
				{
					count++;
				}
			}
			if(count==1)
			{
				System.out.println("unique word is "+s1[i]);
			}
		}
	}
}
