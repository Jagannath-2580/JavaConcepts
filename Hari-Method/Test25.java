class  Test25{

	int x = 10;

	void m1(){
		int x = 50;
		System.out.println(x);     //50
		System.out.println(this.x);  //10
	}
	public static void main(String[] args) {
		Test25 t1 = new Test25();
		t1.m1();
	}
}