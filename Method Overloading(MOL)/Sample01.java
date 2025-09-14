class Sample01 
{
	public static void main(String[] args) 
	{
		byte b=10;
		short s=15;
		char ch='a';
		int i=20;

		Example01 e=new Example01();
		
		e.m1(b);           //byte-arg
		e.m1(s);           ///int-arg
		e.m1(ch);          //int-arg
		e.m1(i);           //int-arg

        System.out.println();
		e.m1(10);          //int-arg
		e.m1(15);           //int-arg
		e.m1('a');           //int-arg
		e.m1(20);            //int-arg

        System.out.println();
		e.m1((byte)10);       //byte-arg
		e.m1(15);             //int-arg
		e.m1('a');            //int-arg
		e.m1(20);             //int-arg
	}
}
