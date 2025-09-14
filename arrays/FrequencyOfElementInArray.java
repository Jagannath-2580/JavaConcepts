/*	Frequency of an Element in An Array */

import java.util.Arrays;
 class FrequencyOfElementInArray
{
	public static void freq(int[] a)
	{
		int[] f = new int[a.length];

		for(int i=0; i<a.length; i++)
		{
			f[i] = 1;

			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]!=-1 && a[j]!=-1 && a[i]==a[j])
				{
					a[j] = -1;
					f[i]++;
				}
			}
		}

		for(int i=0; i<a.length; i++)
		{
			if(a[i]!=-1)
			{
				System.out.println(a[i]+" - "+f[i]);
			}
		}
	}


	public static void main(String[] args) 
	{
		int[] a = {11,22,1,3,19,9,3,22,11,2,4};

		System.out.println(Arrays.toString(a));

		freq(a);

		
	}

	
}