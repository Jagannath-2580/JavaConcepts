class Test02
{
	public static void main(String[] args) 
	{
		System.out.println("main method");
		//boolean bo=5;        //int can't be converted to boolean
//Approach #1: with= operator(variable assignment)
		byte b1=5;
		short s1=5;
		long l1=5;

		//m1(5);            //can't find symbol m1(5) and symbol: method m1(int)
		//m1(b1);             //can't find symbol m1(b1) and symbol: method m1(byte)
		//m1(s1);            //can't find symbol m1(s1) and symbol: method m1(short)
		//m1(l1);            //can't find symbol m1(l1) and symbol: method m1(long)
		System.out.println();

//Approach #2: by using cast operator[(datatype) value]

		//m1(5);
		//m1((byte)5);

//Aproach #3: by using suffix character
		m1(5L);
        
     
		
	}
}
