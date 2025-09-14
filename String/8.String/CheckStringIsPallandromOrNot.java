/*	Check Weather String is palandrom or not?*/

class CheckStringIsPallandromOrNot
{
	public static boolean palandrom(String s)
	{
		String rev = "";
		for(int i=s.length()-1;i>=0; i--)
		{
			rev = rev + s.charAt(i);
		}

		return rev.equalsIgnoreCase(s);
	}
	public static void main(String[] args) 
	{
		String s = "Malayalam";

		System.out.println(palandrom(s));


		

		
		
	}
	
}