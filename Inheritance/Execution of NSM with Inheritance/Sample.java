class Sample extends Example
{
	static int b=m3();

	static{
		System.out.println("sample SB");
	}

	int y=m4();

	{
		System.out.println("sample NSB");
	}

	Sample(){
		System.out.println("sample constructor");
	}

	static int m3(){
		System.out.println("sample SV is created");
		return 30;
	}

	int m4(){
		System.out.println("sample NSV is created");
		return 40;
	}

	void abc(){
		System.out.println("sample abc");
	}

	public static void main(String[] args) {
		System.out.println("Sample main"); 
		
		Sample s=new Sample();

		s.abc();
		s.bbc();

	}


}
