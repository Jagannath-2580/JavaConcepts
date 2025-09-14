//Inheritance 
/*
1. What is an inheritance, why inheritance and when inheritance?
	1. One of the OOP principles
	2. It is a parent-child realtion/IS-A relation

	3. Inheritance is the process of creating new class/new object
	   from an existing class/object for obtaining the existing object
	   type, properties and behaviours to this new object for 
	   either extending or implmenting this existing object functionality.

2. Basically we develop inheritaince 
	for creating sub type object of an exising object
	for extending or implmenting that existing object functionality

3. How can we develop inhertaince? 
	1. by using extends or 
	2. by using implements

	- we must use extends keyword
	    - for deriving a class from another class or 
	    - for deriving an interface from another interface

	- we must use implements keyword
	    - for deriving a class from an interface
	  
	  For example:
	  	interface I1 { }
		class A{ }

		interface I2 extends I1{ }
		class B extends A{ }

		class C implements I1{ }

4. When we must develop inheriatnace?
	- for extending and then reusing exising object functionality

5. When we must not develop inheriatnace?
	- for just reusing exsiting object functionality
	  we must not develop inheriantce, 
	    it creates lot of memory problems and 
		program becomes tight coupling.
	- for just reusing we must implement HAS-A relation
	   just accessing other class members
	   by using that class name or that class object
	   reference.

6. What is the test case we must run to know 
   whether to develop inheritance or not?

   		Apply IS-A test, it you get true -> develop inheritance, else don't

		College   IS-A    Student ?		false ->	don't develop inheritance
		Student   IS-A    Person?		true ->		must develop inheritance

		Zoo			IS-A	Animal			false 
		Zoo			HAS-A	Animal			true 
		
		Lion		IS-A	Animal			true 
		Tiger		IS-A	Animal			true 

7. Sample program, develop inheritance for extending 
	Person as Student

*/

//Person.java
class Person  {   //Super class or Parent class or Base class
	int eyes;
	String name;

	void eat(){
		System.out.println(name + " is eating");	
	}
	
	void sleep(){
		System.out.println(name + " is deep sleeping");	
	}

}

//Student.java
/*class Student extends Person { //Sub class or Child class or Derived class
	int sno;
	String course;

	void listen() { System.out.println(name + " is listening "+ course); }
	void reply() { System.out.println(name + " is replying "+ course); }
	void write() { System.out.println(name + " is writing "+ course); }
	void read() { System.out.println(name + " is reading "+ course); }

}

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
}*/