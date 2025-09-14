// Static member Execution
/*class  SMexecution
{
	static int a=10;
	static {
		System.out.println("SB");        //SB
	}
	public static void main(String[] args) 
	{
		System.out.println("MM");         //MM
	}
	static int b=20;
}*/

class SMexecution
{
	static int a=10;

	static int m1() {
		System.out.println("SV1.a");
		return 10;
	}

	static {
		m1();
		System.out.println("SB1");
	
	}
	
	static int b=20;

	static int m2() {
		System.out.println("SV2.b");
		return 20;
	}

	static void m4() {
		System.out.println("SM");
	}

	public static void main(String[] args) {
		System.out.println("MM");
		//m1();
		//m2();
		//m3();
	}

	static int c=30;

	static int m3() {
		System.out.println("SV3.c");
		return 30;
	}

	static {
		System.out.println("SB2");
	}

}


