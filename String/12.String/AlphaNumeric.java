
/*	Wap to add the in alpha numeric String
	a1bcd45a6dfcd21

	After : 1+45+6+21 = 73
*/


class AlphaNumeric
{

	public static int althaNumeric(String s)
	{
		int total =0, sum=0;

		for(int i=0; i<s.length(); i++)
		{
			char c = s.charAt(i);

			if(Character.isDigit(c))
			{
				int x = Character.getNumericValue(c);

				sum = (sum*10) + x ;
			}

			else
			{
				total += sum;
				sum = 0;
			}
			
		}
		return total+sum;
	}



	public static void main(String[] args) 
	{
		String s="a1bcd45a6dfcd21";
		System.out.println(s);
		System.out.println(althaNumeric(s));
		


		
	}
}