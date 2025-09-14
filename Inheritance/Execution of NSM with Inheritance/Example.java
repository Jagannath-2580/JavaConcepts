class Example 
{
	static int a=m1();

	static{
		System.out.println("example SB");
	}

	int x=m2();

	{
		System.out.println("Example NSB");
	}

	Example(){
		System.out.println("example constructor");
	}

	static int m1(){
		System.out.println("example SV is created");
		return 10;
	}

	int m2(){
		System.out.println("example NSV is created");
		return 20;
	}

	void abc(){
		System.out.println("example abc");
	}

	void bbc(){
		System.out.println("example bbc");
	}

}
