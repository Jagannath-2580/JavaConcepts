/*	Find the frequencty of word ?*/

class FequencyOfWord
{

	public static void main(String[] args) 
	{
		String s = "big black bug is sitting on big black nose of big";

		String[] str = s.split(" ");

		int[] f = new int[str.length];

		for(int i=0; i<str.length; i++)
		{
			f[i] = 1;

			for(int j=i+1; j<str.length; j++)
			{
				if(!str[i].equals("@") && !str[j].equals("@") && str[i].equals(str[j]))
				{
					str[j] = "@";
					f[i]++;
				}
			}
		}

		for(int i=0; i<str.length; i++)
		{
			/*if(!str[i].equals("@") && f[i]>1)  To print duplicate words*/
			if(!str[i].equals("@") )
			{
				System.out.println(str[i] + "---> " + f[i]);
			}
		}


	}

}