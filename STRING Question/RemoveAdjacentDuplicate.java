package stringPrograms;
import java.util.Scanner;
public class RemoveAdjacentDuplicate 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		while(true)
		{
			boolean flag=true;
			for(int i=0;i<s1.length()-1;i++)
			{
				if(s1.charAt(i)==s1.charAt(i+1))
				{
					s1=s1.substring(0,i)+s1.substring(i+2);
					flag=false;
					break;
				}
			}
			if(flag==true)
			{
				System.out.println(s1);
				break;
			}
		}
	}
}
