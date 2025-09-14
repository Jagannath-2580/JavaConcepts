/*	How many words are present in a Sentence?*/
class CountWordInString
{
	public static void main(String[] args) 
	{
		String s = "My name is Khan";
		int count = 0;

		for(int i = 0; i<s.length(); i++)
		{
			if((i==0 && s.charAt(i)!=' ') || (s.charAt(i)!=' ' && s.charAt(i-1)==' ') )
			{
				count++;
			}

		}
		
		System.out.println("Number of Word present in Sentence : "+count);
	}
}