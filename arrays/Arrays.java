import java.util.Scanner;
class Arrays
{
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		int a[] = new int[5];

		//stroing the values in the array

		for(int i=0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}

		System.out.println("=========");

		// Printing the array elements

		for(int i=0; i<a.length; i++)
		{
			System.out.print(a[i]+" ");
		}
	}
}