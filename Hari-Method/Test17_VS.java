class Test17_VS{
	static int a = 10;

	public static void main(String[] args) {
		
		int  a = 50;
		System.out.println(a);              //50 
		System.out.println(Test17_VS.a);     //10  (Because of variable shadowiong)
		
	}
}