/*Second largest number of an Array without doing sorting?*/

import java.util.Arrays;
class SecondLargestNum
{

	public static int secondLargestNum(int[] a)
	{
		int max1 = Integer.MIN_VALUE;
		int max2 = Integer.MIN_VALUE;

		for(int i : a)
		{
			if(max1<i)
			{
				max2 = max1;
				max1 = i;

			}

			else if(max2<i && i!=max1)
			{
				max2 = i;

			}
		}	
		return max2;

	}

	public static void main(String[] args) 
	{
		int[] a = {4,2,7,14, 3, 8,13,14,9,6};

		/*Arrays.sort(a);*/
		
		System.out.println(Arrays.toString(a));

		System.out.println("2nd Largest Number : " + secondLargestNum(a));
		

		
	}

}