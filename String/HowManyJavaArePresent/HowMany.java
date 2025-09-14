/*	how many "java" word is prest in the gibven string?*/
class HowMany
{
	public static void main(String[] args) 
	{
		String s = "java is easy as well as java is easy to understand" + ".java is oo also,java is secured";

		int count = 0;

		while(s.contains("java"))
		{
			count++;

			int index = s.indexOf("java");
			s=s.substring(index+4);
		}
		
		System.out.println(count);
	}
}