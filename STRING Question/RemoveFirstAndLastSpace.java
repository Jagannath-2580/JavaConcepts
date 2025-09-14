package stringPrograms;
import java.util.Scanner;
public class RemoveFirstAndLastSpace 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		System.out.println(s1.trim());
	}
}
