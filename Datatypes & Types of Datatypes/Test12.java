class Test12 
{
	public static void main(String[] args) 
	{
// In an array we can't store heterogeous type values mean incompatible type and higher range type values,it leads to CE: incompatible type
		//int[] ia={3,4,'a',5L,10.5,true};              //CE:incompatible types-possible lossy conversion
		System.out.println(java.util.Arrays.toString(ia));
	}
}