class College {
	public static void main(String[] args) {

		Student s1 = new Student();
		s1.eyes = 2;
		s1.name = "HK";
		s1.sno = 101;
		s1.course = "Java";

		System.out.println(s1.eyes);
		System.out.println(s1.name);
		System.out.println(s1.sno);
		System.out.println(s1.course);
		System.out.println();

		s1.eat();
		s1.sleep();
		System.out.println();

		s1.listen();
		s1.reply();
		s1.write();
		s1.read();


	}
}