class D1
{
	public static void main(String[] args) 
	{
		A1 a=new B1();
        System.out.println(a instanceof Object);     //true
		System.out.println(a instanceof A1);          //true
		System.out.println(a instanceof B1);          //true
		System.out.println(a instanceof C1);          //false
		//System.out.println(a instanceof D1);        //CE: ict

		Object obj=new B1();
		System.out.println(a instanceof Object);       //true
		System.out.println(a instanceof A1);          //true
		System.out.println(a instanceof B1);          //true
		System.out.println(a instanceof C1);          //false
		//System.out.println(a instanceof D1);        //CE: ict








		//System.out.println("Hello D1");       
	}
}
