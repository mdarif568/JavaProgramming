package day13;

public class StaticDemo 
{
	static int a = 10;
	int b = 20;
	
	static void m1()
	{
		System.out.println("Static method....");
	}
	
	void m2()
	{
		System.out.println("Non-static method....");
	}
	
	void m()
	{
		System.out.println(a);  // static variable
		System.out.println(b); // non-static variable
		m1();                 // static method
		m2();                // non-static method
		
		// non-static methods can access static non-static variables and methods directly without
		// creating any object.
	}
	
	
//	public static void main(String[] args) 
//	{
//		System.out.println(a);
//		m1();
//		
//		StaticDemo sd = new StaticDemo();
//		sd.m();   /* this is non-static method but we have to call it by object because we are
//		             calling it from static method.  */
//
//	}

}
