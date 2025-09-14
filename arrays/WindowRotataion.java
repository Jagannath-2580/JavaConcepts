/*window before:{w1,w2,w3,w4,w5} after user click on window, after:{w3,w1,w2,w4,w5}*/

import java.util.*;
import java.util.Arrays;


class WindowRotataion
{
	public static void windowRotate(String[] str, int n)
	{
		String temp = str[n-1];
		for(int i=n-2; i>=0;i--)
		{
			str[i+1] = str[i];
		}

		str[0] = temp;

		System.out.println(Arrays.toString(str));



	}

	public static void main(String[] args) 
	{
		String[] s = {"window1","window2","window3","window4", "window5"};

		int n = 5; //which window to change

		System.out.println(Arrays.toString(s));

		windowRotate(s,n);




		
	}
}