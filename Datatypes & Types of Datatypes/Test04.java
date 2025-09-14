class Test04 
{
	public static void main(String[] args) 
	{
		//float f1=10.5;          //CE:incompatible types: possible lossy conversion from double to float
		float f2=(float)10.5;
		float f3=10.5f;
		System.out.println(f2);
		System.out.println(f3);

		double d1=10.5;
		double d2=10.5d;
		System.out.println(d1);
		System.out.println(d2);

		//boolean bo1=5;     //CE:incompatible types: int cannot be converted to boolean
		//boolean bo2=5L;    
		//bollean bo3=5f;
		//boolean bo4=5d;

	    m1(5); 
		//m1(5.0);
		m1(5.0f);
		m1(5f);
		//m1(5d)
	}

		static void m1(int i) {
			System.out.println("int param i: "+i);
		}
		static void m1(float f) {
			System.out.println("float param f: "+f);
		}
}
