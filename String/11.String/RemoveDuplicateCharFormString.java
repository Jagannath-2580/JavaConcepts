/*	Wap to remove duplicate char from a string*/
import java.util.Arrays;
class RemoveDuplicateCharFormString
{
	public static String removeDuplicateChar(String s)
	{
		char[] c = Anagram.toCharArray(s);

		int count = 0;


		for(int i=0; i<c.length; i++)
		{
			for (int j=i+1;j<c.length ; j++) 
			{
				if(c[i]!='@' && c[j]!='@' && c[i]==c[j])
				{
					c[j] = '@';
					count++;
				}
				
			}
		}

		char[] res = new char[c.length-count];

		int temp = 0;

		for(int i=0; i<c.length; i++)
		{
			if(c[i]!='@')
			{
				res[temp++] = c[i];
			}
		}

		String s1 = new String(res);

		return s1;


	}

	public static void main(String[] args) 
	{
		String s="bcdedcfghd";
		System.out.println(s);
		System.out.println(removeDuplicateChar(s));

		
	}

}