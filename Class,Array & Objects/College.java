//Project #1
class College 
{
	public static void main(String[] args) 
	{
// Create two instances
// From the class student for HK and BK projects
        
		Student s1=new Student();         // for HK
		Student s2=new Student();         // for BK

// initializing s1 instance with HK object values
        s1.sno=101;
		s1.sname="HK";
		s1.scourse="CJ";
		s1.sfee=3500.0;

// initializing s2 instance with HK object values
        s2.sno=102;
		s2.sname="BK";
		s2.scourse="Acting";
		s2.sfee=4500.0;

		System.out.println("\ns1 object value");
		System.out.println(" s1.sno\t: "+ s1.sno);
		System.out.println(" s1.sno\t: "+ s1.sname);
		System.out.println(" s1.sno\t: "+ s1.scourse);
		System.out.println(" s1.sno\t: "+ s1.sfee);


		System.out.println("\ns2 object value");
		System.out.println(" s2.sno\t: "+ s2.sno);
		System.out.println(" s2.sno\t: "+ s2.sname);
		System.out.println(" s2.sno\t: "+ s2.scourse);
		System.out.println(" s2.sno\t: "+ s2.sfee);



	}
}
