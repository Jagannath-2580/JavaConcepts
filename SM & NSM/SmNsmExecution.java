// SM & NSM Exection
class SmNsmExecution 
{
	static {
		System.out.println("SB start");
        SmNsmExecution e2=new SmNsmExecution();
		System.out.println("SB end");
	}

	SmNsmExecution() {
		System.out.println("NPC start");
        SmNsmExecution e3=new SmNsmExecution(5);
		System.out.println("NPC end");
	}

	SmNsmExecution(int x) {
		System.out.println("IPC Executed");
	}

	static int m1() {
		System.out.println("SV a is initialized");
	    return 0;
	}

	int x=m2();

	int m2() {
		System.out.println("NSV x is initialized");
		return 30;
	}

	static {
		System.out.println("SB2 is Executed");
	}

	{
		System.out.println("NSB is Executed");
	}

	public static void main(String[] args)
	{
		System.out.println("main method");
        SmNsmExecution e3=new SmNsmExecution();
        m3();
		e3.m4();
		System.out.println("main End");
	}

	static void m3() {
		System.out.println("m3 start");
        SmNsmExecution e5=new SmNsmExecution();
		System.out.println("m3 end");
	}

	void m4() {
		System.out.println("m4 start");
        SmNsmExecution e6=new SmNsmExecution();
		System.out.println("m4 end");
	}

	static void m5() {
		System.out.println("m5 start");
        SmNsmExecution e7=new SmNsmExecution();
		System.out.println("m5 end");
	}

	static int b=20;
	int y=30;

	static {
		System.out.println("SB3 Executed");
	}

	{
		System.out.println("NSB2 Executed");
	}
	
	static SmNsmExecution e8=new SmNsmExecution(5);
		



}
