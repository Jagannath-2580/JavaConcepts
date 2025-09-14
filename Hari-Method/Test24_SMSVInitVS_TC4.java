class Test24_SMSVInitVS_TC4 {
	static int a;
	static void m1(int a){
		a = Test24_SMSVInitVS_TC4.a;
		System.out.println(a);
	}

	public static void main(String[] args) {
		System.out.println(a);         //0
			m1(50);                    //0
		System.out.println(a);         //0

	}
}