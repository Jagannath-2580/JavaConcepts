package stringPrograms;
public class RainbowColors 
{
	public static void main(String[] args) 
	{
		String s1[]={"violet","indigo","blue","green","yellow","red","orange"};
		String s2="";
		for(int i=0;i<s1.length;i++)
		{
			s2=s1[i];
			System.out.print(s2.charAt(0));
		}
	}
}
