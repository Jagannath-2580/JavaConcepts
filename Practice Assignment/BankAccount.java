class BankAccount
{
	public static void main(String[] args) 
	{
		Bank01 b1=new Bank01();              // object created

		b1.setAccnum(111222333);
		b1.setAcchname("jaga");
		b1.setAccbal(12000);
		System.out.println(b1.getAccnum());
		System.out.println(b1.getAcchname());
		System.out.println(b1.getAccbal());
	    //b1.display();
	}
}
