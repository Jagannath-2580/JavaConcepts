package stringPrograms;
import java.util.Arrays;
import java.util.Scanner;
public class Test4 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		String s2[]=s1.split(" ");
		System.out.println("enter another word");
		String s3=sc.next();
		for(int i=0;i<s2.length;i++)
		{
			if(s2[i].equals("india"))
			{
				s2[i]=s3;
			}
		}
		System.out.println(Arrays.toString(s2));
	}
}
