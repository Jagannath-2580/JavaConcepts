class Block1 
{
	static {
		System.out.println("SB");         //SB
		int a=10;
		System.out.println(a);            //10

		String s1=new String("123");
		System.out.println(s1);           //123
	}


	public static void main(String[] args) 
	{
		System.out.println("Hello");     //Hello
		//System.out.println(a);                     //CE:
		//System.out.println(s1);                    //CE:
	}
}
