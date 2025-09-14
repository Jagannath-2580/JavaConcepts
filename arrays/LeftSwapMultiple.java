/*Left Rotate Multiple Times...*/

import java.util.Arrays;
class LeftSwapMultiple
{

	public static void leftRotate(int[] a, int n)
	{
		
		while(n!=0)
		{
			int temp = a[0];

	    	for (int i=1; i<a.length; i++)
			{
				a[i-1] = a[i];
			}

				a[a.length-1] = temp;

				n--;

		}	

			System.out.println("After Left  Rotate");
			System.out.println(Arrays.toString(a));	
	}


	public static void main(String[] args) 
	{
		int[] a = {5,6,7,8,1,3} ;

		System.out.println("before left roteatre");
		System.out.println(Arrays.toString(a));
		System.out.println();

		leftRotate(a,5);


		
	}
	
}