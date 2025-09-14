//Test_SMEF_TC5.java
class B05 extends A05
{
	static int b=20;

	static {
		System.out.println("In B SB");
		System.out.println("a:"+a);
		System.out.println("b:"+b);  
		System.out.println("b:"+getB());
	}

	static int getB(){
		return b;
	}

	public static void main(String[] args) 
	{
		System.out.println("In B main");
		System.out.println("a:"+a);
		System.out.println("b:"+b);
	}
}
