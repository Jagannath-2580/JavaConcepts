class TestAB8_1 
{
	public static void main(String[] args) 
	{
		B8 b1=new B8();
		A8 a1=new B8();

		System.out.println(b1.a+"..."+b1.x);       //30 ... 40
		System.out.println(a1.a+"..."+a1.x);       //10 ... 20
		System.out.println(B8.a+"..."+A8.a);        //30 ... 10

		b1.a=5;
		a1.a=6;

		System.out.println(b1.a+"..."+b1.x);       //5 ... 40
		System.out.println(a1.a+"..."+a1.x);       //6 ... 20
		System.out.println(B8.a+"..."+A8.a);       //5 ... 6
	}
}
