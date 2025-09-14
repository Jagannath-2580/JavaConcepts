/*Write a program to print factors but not print the same Number of a given numnber form an array*/
/*Hint:- factors of 20 [1,6,3,10,15, 20] Ans:1,10 */

class FactorsOfNumberInArray
{
	public static void printFacrtors(int[] a, int num)
	{
		for(int i=0; i<a.length; i++)
		{
			if(num%a[i]==0 && a[i]!=num)
			{
				System.out.println(a[i]);
			}
		}
	}
	public static void main(String[] args) 
	{
		int[] a = {2,7,1,5,10,15,20,40,60};
		int num = 20;

		printFacrtors(a, num);

		
	}
}