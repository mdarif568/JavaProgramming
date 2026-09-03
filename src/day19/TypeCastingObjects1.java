package day19;

class Parent
{
	String name="john";
	
	void m1()
	{
		System.out.println("This is m1 from parent...");
	}
}

class Child extends Parent
{
	int id =101;
	
	void m2() 
	{
		System.out.println("This is m2 from child...");
		
	}
}

public class TypeCastingObjects1 {

	public static void main(String[] args) 
	{
		/*Child c = new Child();
		System.out.println(c.name);
		c.m1(); // from parent
		System.out.println(c.id);
		c.m2();  // from child 
		*/
	/*
		Parent p = new Child();  // upcasting
		System.out.println(p.name);
		p.m1(); // from parent
		
//		System.out.println(c.id);  // we cannot access it because the reference variable is from parent
//		p.m2();  // from child  // we cannot access it because the reference variable is from parent 
		*/
		
		// downcasting
		Parent p = new Parent();
		
		Child c = (Child)p;
		System.out.println(c.name);
		System.out.println(c.id);
		c.m1();
		c.m2();
		
		
		
		
		
		
	}

}
