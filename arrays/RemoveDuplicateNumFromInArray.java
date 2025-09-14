/*WAP to remove duplicats from array a = {10,2,3,6,8,19,2,7,6,2,8,17}, In output: {10,2,3,6,8,19,7,17}*/

import java.util.Arrays;
class RemoveDuplicateNumFromInArray
{
	public static void removeDuplicate(int[] a)
	{
		int count = 0;
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]!=-1 && a[j]!=-1 && a[i]==a[j])
				{
					a[j] = -1;
					count++;
				}
			}
		}

		int[] res = new int[a.length-count];
		int temp = 0;

		for(int i=0; i<a.length; i++)
		{
			if(a[i]!=-1)
			{
				res[temp] = a[i];
				temp++;
			}
		}

		System.out.println("After Array : "+Arrays.toString(res));


	}

	public static void main(String[] args) 
	{
		int[] a = {10,2,3,6,8,19,2,7,6,2,8,17};

		System.out.println("Before Array : " + Arrays.toString(a));

		removeDuplicate(a);



		
	}
}