/*class Example1 
{
	static int a=1;

	public static void main(String[] args) 
	{
		System.out.println(a);
	}
}*/

class Example1
{
    static void m1(){
		System.out.println("m1");
	}
	static int m2(){
	    System.out.println("m2");
		return 50;
	}

	public static void main(String[] args){
		m1();
		m2();
		System.out.println(m2());
	}

}
