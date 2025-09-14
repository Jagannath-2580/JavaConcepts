/*write a program to murge two arrays.*/

import java.util.Arrays;

class MergeTwoArray
{
	public static void merge(int[] a, int[] b)
	{
		int [] c = new int [a.length + b.length];
		int k = 0;
		for(int i=0 ; i<c.length; i++)
		{
			if(i<a.length)
			{
				c[i] = a[i];
			}
			else
			{
				c[i] = b[k++];
			}
		}

		System.out.println(Arrays.toString(c));

	}
	public static void main(String[] args) 
	{
		int[] a = {1,2,3};
		int[] b = {4,5,6};

		merge(a,b);
		
		
		
	}
}