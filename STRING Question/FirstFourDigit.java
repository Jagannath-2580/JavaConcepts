import java.util.Scanner;
public class FirstFourDigit 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.next();
		String s2=s1.substring(0,4);
		System.out.println(s2.concat("*****"));
	}
}
