class ReverseElementInForEach
{
	public static void main(String[] args) 
	{
		int[] a = {4,5,6,7,8};

		int temp = a.length-1;

		for(int i : a)
		{
			System.out.println(a[temp]);
			temp--;
		}
		
	}
}