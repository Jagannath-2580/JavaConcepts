//Test_SMEF_TC3.java
class A03
{
	static int m1() {
	    System.out.println("A SV");
		return 10;
	}

	static {
		System.out.println("A SB");
	}

	static int a=m1();

	public static void main(String[] args) 
	{
		System.out.println("A MM");
	}
}

