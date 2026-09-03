package day16;

interface Shape
{
	int length = 10;  // final & static
	int width = 20;   // final & static
	
	void circle();    // abstract method
	
	default void square()
	{
		System.out.println("This is square - default method");
	}
	
	static void rectangle()
	{
		System.out.println("This is rectangle - static method");
	}
}


public class InterfaceDemo implements Shape
{
	
	public void circle()
	{
		System.out.println("This is circle - abstract method");
	}

	public static void main(String[] args) 
	{
		InterfaceDemo id = new InterfaceDemo();
//		id.length = 10;  // cannot be changed because variable in an interface is always final
		id.circle();
		
		id.square();
		
//		rectangle();  // it cannot be accessed directly because it is not part of this class
		
		Shape.rectangle();

	}

}
