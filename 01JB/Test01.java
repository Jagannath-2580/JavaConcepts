//DAY 12
class Test01 {
	public static void main(String[] args) 
	{
		//10                        //CE:it have 2 error -not a statement/Expected
		//10;                       //not a statement
		//a=10;                    //can not find symbol
		//int;					   //not a statement
		int a;
		a=10;
		System.out.println(a);       //10


		int c=30;
		System.out.println(c);      //30

		//int c=40;                 //Compile error: variable c is already defined in method main(String[])
		//System.out.println(c);
        c=40;
		System.out.println(c);      //40

		int d;
		//System.out.println(d);     //CE: variable d might not have been initialized

		d=50;
		System.out.println(d);       //50

//DAY 13
//POINT #01:
        int e;  
        //e=9010454584;            //it gives the console- integer number too large
		//e=true;                  //bollen con not be converted to int
        //e="a";                     //String can not be converted to int
		
	}
}
