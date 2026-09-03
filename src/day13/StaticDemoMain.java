package day13;

public class StaticDemoMain 
{
	
	public static void main(String[] args) 
	{
		System.out.println(StaticDemo.a);  // Here we need to mention class name because we 
		                                  //  have defined variable and methods in another class
		StaticDemo.m1();
		
		StaticDemo sd = new StaticDemo();
		sd.m();   /* this is non-static method but we have to call it by object because we are
		             calling it from static method.  */

	}

}
