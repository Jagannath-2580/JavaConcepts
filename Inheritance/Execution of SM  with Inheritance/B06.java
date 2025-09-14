//Test_SMEF_TC6.java

class B06 extends A06
{
	static int b=20;

	static {
		System.out.println("In B SB");
		System.out.println("a:"+a);
		System.out.println("b:"+b);  
	}

	public static void main(String[] args) 
	{
		System.out.println("\nIn B MM");
		System.out.println("a:"+a);
		System.out.println("b:"+b);
	}
}
