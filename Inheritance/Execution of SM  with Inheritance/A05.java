//Test_SMEF_TC5.java
class A05 
{
	static int a=10;

	static {
		System.out.println("In A SB");
		System.out.println("a:"+a);
		//System.out.println("b:"+b);         //CE: cfs
		System.out.println("b:"+B05.b);
		System.out.println("b:"+B05.getB());
	}
}
