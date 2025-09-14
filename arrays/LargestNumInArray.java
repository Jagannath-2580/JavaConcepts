/*write a program to find largest number in an Array?*/

import java.util.Arrays;
class LargestNumInArray
{
	public static int largestNumInArray(int[] a)
	{
		int max = Integer.MIN_VALUE;

		for(int i : a)
		{
			if(max<i)
			{
				max = i;
			}
		}
		return max;
	}
	

	public static void main(String[] args) 
	{

		int[] a = {4,2,1,7,3,8,13,9,6};

		System.out.println(Arrays.toString(a));

		System.out.println("largest Number : " + largestNumInArray(a));


		
	}
	
} 