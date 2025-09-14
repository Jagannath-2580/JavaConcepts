class Company
{
	void display(Employee emp) {
		System.out.println(emp.eno+" "+emp.ename+" "+emp.edept+" "+emp.sal);
	}
	void annsal(Employee emp) {
		System.out.println("Annual saal:"+(emp.sal*12));
	}
	void incrsal(Employee emp,int perc) {
		emp.sal=emp.sal+(emp.sal*perc/100);
	}

	
}
