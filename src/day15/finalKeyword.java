package day15;

/*
 * final - used for variables, methods, and class
 * 1) Variable - we cannot change the value of variable when declared as final*/

class Test
{
	int x=100;
	final int y = 200;
	
}

public class finalKeyword {

	public static void main(String[] args) 
	{
		Test t = new Test();
		t.x=200; // we can change it because it is not final
		
//		t.y = 300;  // It will give error because y is defined as final 

	}

}
