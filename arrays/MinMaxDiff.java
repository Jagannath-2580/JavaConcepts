/*	Find MinDiff=1 and MaxDifference = 18  in an Array a={10,2,8,6,3,20}*/

import java.util.Arrays;
class MinMaxDiff
{
	public static void minMaxDiff(int[] a)
	{
		int min = Integer.MAX_VALUE;
		int max = Integer.MIN_VALUE;
		for(int i = 0; i<a.length ; i++)
		{
			for(int j = i+1; j<a.length ; j++)
			{
				int diff = Math.abs(a[i] - a[j]);

				
				min = Math.min(min,diff);
				max = Math.max(max,diff);

			/*	int diff = a[i]-a[j];

				if(diff<0)
					diff*=-1;

				if(min>diff)
					min = diff;
				if(max<diff)
					max = diff;	
*/
			}
			
		}

		System.out.println("Max Differcence :" + max);
		System.out.println("Min Differcence :" + min);

	}

	public static void main(String[] args) 
	{
		int[] a = {10,2,8,6,3,20};


		minMaxDiff(a);



		
	}
	
}