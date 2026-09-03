package day14;

/*
 * Day-14
Inheritance

Acquiring all the properties (Variables) & behaviour (methods) from one class to another class 
is called inheritance.

Objective
1. Re-usability
2. Avoid duplication

Types
1. Single
2. Multi level
3. Hierarchy
4. Multiple    */


//public class A   // only 1 class should have public which is main class
class A
{
	int a = 100;
	void display()
	{
		System.out.println(a);
	}
}

class B extends A   // here A is parent class and B is child class acquiring all variables and 
                   //  	methods from A
{
	int b = 200;
	void show()
	{
		System.out.println(b);
	}
}


public class InheritanceTypes {

	public static void main(String[] args) 
	{
		B b = new B();
		
		System.out.println(b.a);
		System.out.println(b.b);
		
		b.display();
		b.show();

	}

}
