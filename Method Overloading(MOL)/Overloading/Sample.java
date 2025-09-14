class Sample 
{
	public static void main(String[] args) 
	{
		Example e=new Example();

		e.m1(10,20.345f);
		e.m1(20.345f,10);

		//e.m1(10,20);        //CCE:reference to m1 is ambigious
	}
}
