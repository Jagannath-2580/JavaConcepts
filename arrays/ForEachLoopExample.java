class ForEachLoopExample
{
	public static void main(String[] args) 
	{
		int[] a = {4,5,6,7,8};

		for(int i : a)
		{
			if(i%2==0)
			{
				System.out.println(i);
			}
		}
		
	}
}