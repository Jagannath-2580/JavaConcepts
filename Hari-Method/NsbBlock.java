class NsbBlock 
{
	{
		System.out.println("NSB");                  //NSB
	}
	static{
		System.out.println("NPC");
	}                                                                    
	NsbBlock (int a){                                                    
		System.out.println("IPC");
	}
	NsbBlock (String s){
		System.out.println("SPC");
	}


	public static void main(String[] args) 
	{
		System.out.println("main");             //main

		NsbBlock e1;     //not object
		e1=new NsbBlock();      //it is object - non static member are executed here
		NsbBlock e2=new NsbBlock(5);
		NsbBlock e3=new NsbBlock("HK");
	}
}
