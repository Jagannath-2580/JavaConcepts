class Example
{
	void add(){
		System.out.println("no-arg add");
	}

	void add(int a){
		System.out.println("int-arg add");
	}

	void add(String str){
		System.out.println("String-arg add");
	}

	/* int add(String s){
		System.out.println("String-arg add");
		return 10;
       }*/


	public static void main(String[] args) 
	{
		Example e=new Example();

		e.add();              //no-arg add
		e.add(10);            //int-arg add
		e.add("abc");         //string-arg add
	}
}
