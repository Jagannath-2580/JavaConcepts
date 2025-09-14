package p2;

import p1.A;
class C extends A
{
	public static void main(String[] args) 
	{
		A a1 = new A();
		//System.out.println("a1.a:"+ a1.a);
		//System.out.println("a1.b:"+ a1.b);
		//System.out.println("a1.c:"+ a1.c);
		System.out.println("a1.d:"+ a1.d);

		C c1 = new C();
		//System.out.println("c1.a:"+ c1.a);
		//System.out.println("c1.b:"+ c1.b);
		System.out.println("c1.c:"+ c1.c);
		System.out.println("c1.d:"+ c1.d);
	}
}
