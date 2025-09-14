/*Right Rotate Multiple*/

import java.util.Arrays;
class RightRotateMultiple
{

	public static void rightRotate(int[] a, int n)
	{
				while(n!=0)
				{
					int temp = a[a.length-1];

					for(int i=a.length-2; i>=0; i--)
					{
						a[i+1] = a[i];
					}

						a[0] = temp;

						n--;

					}
	

					System.out.println("After Left  Rotate");
					System.out.println(Arrays.toString(a));


	}
	
	public static void main(String[] args) 
	{
		int[] a = {10,1,8,11} ;

		System.out.println("before left roteatre");
		System.out.println(Arrays.toString(a));
		System.out.println();

		rightRotate(a, 3);

		
	}
}