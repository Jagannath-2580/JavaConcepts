class Test 
{

//Example-2

	/*static void m3(Example e){
		e.m1();

		Sample s=(Sample)e;
		s.m2();
	}

	public static void main(String[] args){
		Test.m3(new Sample());

		Test.m3(new Example());         //CE: ClassCastException
	}*/



//Example-3

	/*static void m3(Example e){
		e.m1();

		if(e instanceof Sample){
			Sample s=(Sample)e;
			s.m2();
		}
	}

	public static void main(String[] args){
		Test.m3(new Sample());

		Test.m3(new Example());
	}*/


//Example-3

	static void m3(Object obj){
		if(obj instanceof Example)
		{
			Example e=(Example)obj;
		    e.m1();
		}

		else if (obj instanceof Sample)
		{
            Sample s=(Sample)obj;
			s.m1();
		    s.m2();
		}
	}

	public static void main(String[] args){
		Test.m3(new Example());
		Test.m3(new Sample());
		Test.m3(new Object());
	}



}
