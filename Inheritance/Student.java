
class Student extends Person { //Sub class or Child class or Derived class
	int sno;
	String course;

	void listen() { System.out.println(name + " is listening "+ course); }
	void reply() { System.out.println(name + " is replying "+ course); }
	void write() { System.out.println(name + " is writing "+ course); }
	void read() { System.out.println(name + " is reading "+ course); }

}

