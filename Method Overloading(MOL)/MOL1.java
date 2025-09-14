class MOL1 
{
	void m1(int a){
		System.out.println("int-arg");
	}

	void m1(char ch){
		System.out.println("char-arg");
	}

	static int m2(){
		return 'a';
	}

	static char m3(){
		return 97;
	}


	public static void main(String[] args) 
	{
		MOL1 a1=new MOL1();

		a1.m1(99);                   //int-arg     
		a1.m1('c');                //char-arg
		a1.m1((char)100);            //char-arg
		a1.m1((int)'d');             //int-arg

		System.out.println();
		int i1=97;    
		int i2='a';
		char ch1=98;
		char ch2='b';

		a1.m1(i1);           //int-arg
		a1.m1(i2);            //int-arg
		a1.m1(ch1);           //char-arg
		a1.m1(ch2);           //char-arg

		System.out.println();
		a1.m1((char)i1);         //char-arg
		a1.m1((int)ch1);          //int-arg

		System.out.println();
		a1.m1(i1+i2);            //int-arg
		a1.m1(ch1+ch2);          //int-arg

		System.out.println();
		a1.m1(10+'a');           //int-arg 
		a1.m1('a'+'b');           //int-arg
		a1.m1((char)('a'+'b'));     //char-arg 
		a1.m1((char)'a'+'b');       //int-arg

		System.out.println();
		a1.m1(m2());        //int-arg
		a1.m1(m3());        //char-arg
		
	}
}
