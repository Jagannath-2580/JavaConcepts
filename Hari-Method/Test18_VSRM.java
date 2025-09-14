class Test18_VSRM{
	static int a = 10;

	public static void main(String[] args) {
		
		System.out.println(a);                     //10
		System.out.println(Test18_VSRM.a);         //10
		System.out.println();

		int  a = 50;
		System.out.println(a);                     //50
		System.out.println(Test18_VSRM.a);         //10
		System.out.println();

		a = 60;
		System.out.println(a);                     //60
		System.out.println(Test18_VSRM.a);         //10
		System.out.println();

		Test18_VSRM.a = 70;
		System.out.println(a);                     //60
		System.out.println(Test18_VSRM.a);         //70
		System.out.println();
/*
		b = 90;
		System.out.println(b);
		System.out.println(Test18_VSRM.b);
*/
	}
}