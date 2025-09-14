package stringPrograms;
import java.util.Arrays;
public class ApplyOneWordPlaceAnotherWord 
{
	public static void main(String[] args) 
	{
		String s1="india is nice";
		String s2[]=s1.split(" ");
		for(int i=0;i<s2.length;i++)
		{
			if(s2[i].equals("india"))
			{
				s2[i]="banglore";
			}
		}
		System.out.println(Arrays.toString(s2));
	}
}
