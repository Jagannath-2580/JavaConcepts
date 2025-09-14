class Test06
{
	public static void main(String[] args) 
	{
		//boolean bo1=1;                 //CE:incompatible types -int can't be converted to boolean     
		//boolean bo1=0;                 //CE:incompatible types-int can't be converted to boolean
		
		boolean bo2=true;
		boolean bo3=false;

		System.out.println(bo2);
		System.out.println(bo3);

		if(true) {}
		if(false) {}
		//if(1) {}                  //CE:incompatible types -int can't be converted to boolean    
		//if(0) {}                   //CE:incompatible types -int can't be converted to boolean    
	}
}
