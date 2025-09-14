/*	Arrange the strin in asscending order?*/
import java.util.Arrays;
class StringInAscendingOrder
{
	public static String arrangeInAscendingOrder(String s)
	{
		char[] c = s.toCharArray();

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

		String res = new String(c);

		return res;
	}
//equalsIgnoreCase

	public static void main(String[] args) 
	{
		String s = "madam";

		System.out.println("Before String : " + s);

		System.out.println("After String : " +  arrangeInAscendingOrder(s));






		
	}

}