package stringPrograms;
import java.util.Scanner;
public class SeparatedByComma 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		System.out.println(s1.charAt(0)+","+s1.charAt(s1.length()-1));
	}
}
