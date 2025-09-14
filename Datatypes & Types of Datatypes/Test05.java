class Test05 
{
	public static void main(String[] args) 
	{
		//System.out.println(a);            //CE: can't find symbol
		System.out.println(1);               // it succesfully compile and it gives the output 1
		//System.out.println(@);             //Identifier expected
		
		
	    System.out.println('a');         //a
		System.out.println('1');		//1 (chartype)
		System.out.println('@');        // @

		char ch1='a';
		char ch2='1';
		char ch3='@';

		System.out.println(ch1);
		System.out.println(ch2);
		System.out.println(ch3);

		System.out.println('1');
		//System.out.println('10');          //more that one character

		System.out.println('a');
		//System.out.println('ab');          //more that one character

		//System.out.println('');             //no character       
		System.out.println(' ');          
		//System.out.println('  ');            //two space character





	}
}
