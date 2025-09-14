class Sample_Final extends Example_Final
{
	void m1()
	{
		System.out.println("B m1");
	}

	void m2()
	{
		System.out.println("B m2");
	}
	public static void main(String[] args) 
	{
		Sample_Final s=new Sample_Final();

		s.m1();
		s.m2();             // m2() in Sample_Final cannot override m2() in Example_Final
		s.m3();
	}
}
