class Test26{
	static int a;
	static void m1(int x){
		a = x;
		System.out.println(a);
	}

	public static void main(String[] args) {
		System.out.println(a);   //0
			m1(50);              //50
		System.out.println(a);    //50
	}
}