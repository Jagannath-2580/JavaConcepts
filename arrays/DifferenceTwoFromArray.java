/*array a = {1,8,6,10,3,12}  pairs of number whose differs is two? output : [1,3],[8,6],[8,10],[10,12]*/

class DifferenceTwoFromArray
{
	public static void printPairs(int[] a, int value)
	{
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				/*int res = Math.abs(a[i]-a[j]);*/

				if(Math.abs(a[i]-a[j]) == value)
				{
					System.out.println(a[i]+" , "+a[j]);
				}
			}
		}
	}


	public static void main(String[] args) 
	{
		int[] a = {1,8,6,10,3,12};
		printPairs(a,2);
		
	}

	
}