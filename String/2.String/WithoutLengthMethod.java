/*	ShouldNot Use Length() find length of string?*/
class WithoutLengthMethod
{
	

	public static void main(String[] args) 
	{
		String s = "My name is Rocky...";

		int count = 0;

		char[] c = s.toCharArray();

		for(char x : c)
		{
			count++;
		}
		System.out.println(count);
		
		
	}

	
}