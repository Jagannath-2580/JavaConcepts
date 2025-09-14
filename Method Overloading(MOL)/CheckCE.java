class CheckCE
{
	//void m1(float f){}
	//void m1(char ch){}
	void m1(double d){}


	public static void main(String[] args) 
	{
		CheckCE c=new CheckCE();

		/*c.m1(10);
		c.m1('a');
		c.m1(45L);
		//c.m1(4.5);      //CE:possible lossy conversion from double to float*/


		/*c.m1(10);       //CE:possible lossy conversion from int to char
		c.m1('a');
		//c.m1("a");      //CE:possible lossy conversion from String to char 
		c.m1((char)10);*/

        c.m1(10);
        c.m1('a');
        c.m1(54L);
        c.m1(46.043f);
        c.m1(568.954);
        //c.m1(true);        //CE:possible lossy conversion from boolean to double

		
	}
}
