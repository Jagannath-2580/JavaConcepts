//Test_SMEF_TC2.java
class B02 extends A02
{	static int b=m2();
	static int m2() {
	    System.out.println("B SV");
		return 20;
	}

	static {
		System.out.println("B SB");
	}

	public static void main(String[] args) 
	{
		System.out.println("B MM");
	}
}