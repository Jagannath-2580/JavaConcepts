class InsideMethod
{
	public static void myMethod(int a[])
	{
		for(int i=0; i<a.length; i++)
		{
			System.out.println(a[i]);
		}
	}
	public static void main(String[] args) 
	{
		int a[] = {4,7,2};
		myMethod(a);
		
	}
}