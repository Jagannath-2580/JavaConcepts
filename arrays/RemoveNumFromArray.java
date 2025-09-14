/*
Write a program to remove an Number from a particular Index from an Array?
a = {6,3,1,8,10}  Output : {6,3,15,1,8,10}
*/

import java.util.Scanner;
import java.util.Arrays;
class RemoveNumFromArray
{

	public static void removeNumber(int[] a, int index)
	{

		int[] res = new int[a.length-1];

		for(int i=0; i<res.length; i++)
		{
			if(i<index)
				res[i] = a[i];
			else
				res[i] = a[i+1];
		}
		System.out.println(Arrays.toString(res));
		


	}
	public static void main(String[] args) 
	{

		int[] a = {6,3,1,8,10};

		Scanner sc = new Scanner(System.in);
		System.out.println("Before Array : " + Arrays.toString(a));
		System.out.println("enter the index value");
		int index=sc.nextInt();
		if(index>=0&&index<=a.length+1)
		{
			System.out.println("you removed the value from this index "+ index + " Number" );
		}
		else 
		{
			System.out.println("invlaid index value");
		}	


		removeNumber(a, index);
		}

		
	}

