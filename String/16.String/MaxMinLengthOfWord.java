/*	WAP to print which word having max length and which having min length?*/

class MaxMinLengthOfWord
{
	public static String[] removeDuplicates(String[] str)
	{
		//storing '@' at duplicates

		int count = 0;
		for(int i=0; i<str.length; i++ )
		{
			for(int j=i+1; j<str.length; j++)
			{
				if(!str[i].equals("@") && !str[j].equals("@") && str[i].equals(str[j]))
				{
					str[j] = "@";
					count++;
				}
			}
		}

		//creating new string array

		String[] new_str = new String[str.length-count];

		//storing the values which are not '@'


	}

	public static void main(String[] args) 
	{


		
	}

}