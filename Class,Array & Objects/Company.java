//Company.java
class Company  
{
	public static void main(String[] args) 
	{

// create two instances
// for the employee Hari and Balaya projects
		Employee e1=new Employee(); 
		Employee e2=new Employee(); 


//initializing e1 instance with Hari projects
        e1.eno=103;
		e1.ename="Hari";
		e1.edept="Penter";
		e1.esalary=5000.0;

//initializing e2 instance with Balaya projects
        e2.eno=104;
		e2.ename="Balaya";
		e2.edept="labour";
		e2.esalary=6000.0;
		
		System.out.println("\ne1 object values:");
		System.out.println(" e1.eno\t\t: " + e1.eno);
		System.out.println(" e1.ename\t: " + e1.ename);
		System.out.println(" e1.edept\t: " + e1.edept);
		System.out.println(" e1.esalary\t: " + e1.esalary);

		System.out.println("\ne2 object values:");
		System.out.println(" e2.eno\t\t: " + e2.eno);
		System.out.println(" e2.ename\t: " + e2.ename);
		System.out.println(" e2.edept\t: " + e2.edept);
		System.out.println(" e2.esalary\t: " + e2.esalary);

	}
}
