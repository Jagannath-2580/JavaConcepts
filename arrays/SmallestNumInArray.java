/*Smallest Number of an Array*/
import java.util.Arrays;
class SmallestNumInArray
{
	public static int smallestNumInArray(int[] a)
	{
		int min = Integer.MAX_VALUE;

		for(int i : a)
		{
			if(min>i)
			{
				min = i;
			}
		}
		return min;
	}
	

	public static void main(String[] args) 
	{

		int[] a = {4,2,1,7,3,8,13,9,6};

		System.out.println(Arrays.toString(a));

		System.out.println("smallest Number : " + smallestNumInArray(a));


		
	}
	
} 