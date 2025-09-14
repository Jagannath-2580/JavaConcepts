class Block  
{ 
    static int a=10;

	static{
   
        System.out.println(a);                          //10
	}
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");             //Hello World   
		System.out.println(a);                       //10
	}
}
