/*class Test31_ifr{
	static int a = m1();
	static int m1(){
		System.out.println("From m1 a: "+a);         //0
		return 50;
	}
	static{
		System.out.println("From SB a: "+a);          //50
	}
	public static void main(String[] args){
		System.out.println("From MM a: "+a);          //50
	}
}*/



/*class Test31_ifr{
	static int m1(){
		System.out.println("From m1  a: "+a);
		return 70;
	}
	static{
		//System.out.println("From SB1 a: "+ a);
		a = 50;
	}
	static int a = m1();
	static{
		System.out.println("From SB2 a: "+a);
	}
	public static void main(String[] args){
		System.out.println("From MM  a: "+a);
	}
}*/



/*class Test31_ifr {
	static{
		int a = 50;		
		System.out.println("a: "+ a);                  //50
		//System.out.println("a: "+ Test31_ifr.a);
	}
	static int a = m1();
	static int m1(){
		System.out.println("a: "+a);                  //0 (because of Variable shadowing)
		return 70;
	}
	static{
		System.out.println("a: "+a);                  //70
	}
	public static void main(String[] args){
		System.out.println("a: "+a);                  //70
	}
	static{
		System.out.println("a: "+a);                  //70
	}
}*/


/*class Test31_ifr{
	static{
		a = 50;		
		//System.out.println("a: "+ a);                  //CE: ifr
		System.out.println("a: "+ Test31_ifr.a);          //50
	}
	static int a = m1();
	static int m1(){
		System.out.println("a: "+a);                     //50
		return 70;
	}
	static{
		System.out.println("a: "+a);                     //50
	}
	public static void main(String[] args){
		System.out.println("a: "+a);                     //50
	}
	static{
		System.out.println("a: "+a);                     //50
	}
}*/




/*class Test31_ifr{
	static{
		//System.out.println("a: "+ a);
		System.out.println("a: "+ Test31_ifr.a);          //0
		 int a = 50;		
		System.out.println("a: "+ a);                     //50
		System.out.println("a: "+ Test31_ifr.a);          //0
	}
	static int a = m1();
	static int m1(){
		System.out.println("a: "+a);                     //0
		return 70;
	}
	static{
		System.out.println("a: "+a);                    //70
	}
	public static void main(String[] args){
		System.out.println("a: "+a);                    //70
	}
}*/


//Error
/*class Test31_ifr {
	//static int a = a; 
	public static void main(String[] args) {
	    //int b = b; 
		//System.out.println("a: "+a);
		System.out.println("b: "+b);
	}
}*/



class Test31_ifr {
	static int a = Test31_ifr.a;
	public static void main(String[] args) {
//		int b = b;
		System.out.println("a: "+a);
//		System.out.println("b: "+b);
	}
}