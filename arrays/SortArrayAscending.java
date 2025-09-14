/*WAP to sort the array in ascending order?*/

import java.util.Arrays;
class SortArrayAscending
{
	public static void sortArrayAscending(int[] a)
	{
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				//For desending order do "a[i]<a[j]"
				if(a[i]>a[j])  
				{
					//x=y-x+(y=x)

					a[i] = a[j]-a[i]+(a[j]=a[i]);
				}
			}
		}

		System.out.println("After shorting : " + Arrays.toString(a));
	}




	public static void main(String[] args) 
	{
		int[] a = {1,8,6,10,3,12};

		System.out.println("Before shorting : " + Arrays.toString(a));

		sortArrayAscending(a);

		
	}
	
}