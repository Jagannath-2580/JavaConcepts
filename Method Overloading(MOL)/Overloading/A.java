class A 
{
	void m1(Example e){
		System.out.println("Example-arg");
	}

	void m1(Sample s){
		System.out.println("Sample-arg");
	}

	public static void main(String[] args) 
	{
		A a=new A();
		
		a.m1(new Example());
		a.m1(new Sample());
		//a.m1("abc");
		a.m1(null);
	}
}
