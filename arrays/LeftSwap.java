import java.util.Arrays;
class LeftSwap
{

	public static void leftRotate(int[] a)
	{
		/*
		Method-1:-

		int temp = a[0];

	    for (int i=1; i<a.length; i++)
		{
			a[i-1] = a[i];
		}

		a[a.length-1] = temp;

		*/

		for(int i=1; i<a.length ; i++)
			{
				/*
				Reference:-
				 x = a[i-1]
				 y = a[i]
				 x=y-x + (y=x)
				 */
				a[i-1] = a[i]- a[i-1] + (a[i] = a[i-1]);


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

		leftRotate(a);


		
	}
}