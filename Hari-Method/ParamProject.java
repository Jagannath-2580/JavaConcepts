class ParamProject 
{
	public static void main(String[] args) {
	
		Company cmp=new Company();

		Employee e1=new Employee();

		e1.eno=101;
		e1.ename="HK";
		e1.sal=10000;
		e1.edept="CJ";

		cmp.display(e1);
		cmp.annsal(e1);
		cmp.incrsal(e1,20);


		System.out.println("current sal:"+e1.sal);
	}
}
