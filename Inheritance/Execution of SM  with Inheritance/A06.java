//Test_SMEF_TC6.java
class A06
{
	static int a=10;

	static {
		System.out.println("In A SB");
		System.out.println("a:"+a);
		System.out.println("b:"+B06.b);  
	}

	public static void main(String[] args) 
	{
		System.out.println("\nIn A MM");
		System.out.println("a:"+a);
		System.out.println("b:"+B06.b);
	}
}
