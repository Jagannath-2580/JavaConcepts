/*	Remove Spaces from the string */

class RemoveSpace
{
	public static void main(String[] args) 
	{
		String s = "My favorite language is Telugu";

		String res = "";

		for(int i = 0; i<s.length(); i++)
		{
			if(s.charAt(i) != ' ')
			{
				res = res + s.charAt(i);
			}
		}
		System.out.println(res);
		
	}
}