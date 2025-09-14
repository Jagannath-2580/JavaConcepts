/*Logic for Only for one missing number in Array*/

import java.util.Arrays;
class FindMissingNumInArray
{
	public static int missingNumber(int[] a)
	{
		int n = a.length+1;
		int sum1 = (n*(n+1))/2;

		int sum2 =0;
		for(int i=0; i<a.length;i++)
		{
			sum2+=a[i];
		}

		return (sum1-sum2);
	}
	public static void main(String[] args) 
	{
		int[] a = {1,2,3,4,5,6,7,9,10};

		System.out.println(Arrays.toString(a));

		System.out.println("Missing Number is " + missingNumber(a));
		
	}
}