/*	Check weather the string is Anagram or not?
example : RACE -> CARE ACER
SILENT -> LISTEN

*/
import java.util.Arrays;

class Anagram
{
	public static char[] toCharArray(String s)
	{
		char[] c = new char[s.length()];

		for(int i=0; i<s.length(); i++)
		{
			c[i] = s.charAt(i);
		}

		System.out.println(Arrays.toString(c));

		return c;

	}
	public static void sort (char[] c)
	{
		for(int i=0; i<c.length; i++)
		{
			for(int j=i+1; j<c.length; j++)
			{
			if(c[i]>c[j])
			{
				char temp = c[i];
				c[i] = c[j];
				c[j] = temp;
			}

			}
			
		}
	}

	public static boolean equals(char[] c1, char[] c2)
	{
		boolean flag = true;

		for(int i = 0; i<c1.length; i++)
		{
			if(c1[i]!= c1[i])
			{
				flag = false;
			}
		}
		return flag;
	}
	public static void main(String[] args) 
	{
		String s1 = "ACER";
		String s2 = "RACE";

		System.out.println();

		if(s1.length()!=s2.length())
		{
			System.out.println("there is no matching words");
		}
		else 
		{
			char[] c1=toCharArray(s1);
			char[] c2=toCharArray(s2);
			sort(c1);
			sort(c2);
			if((equals(c1,c2)))
			{
				System.out.println("Anagram");
			}
			else 
			{
				System.out.println("No Anagram");
			}
		}

		
	}

}