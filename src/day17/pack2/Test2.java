package day17.pack2;

import day17.pack1.Test1; //for Test1 class
import day17.pack1.*; //for all classes

public class Test2 extends Test1 {

	public static void main(String[] args) {
		
//		Test1 t = new Test1(); //default
//		System.out.println(t.x);
//		t.m1();  // not able to access. get access via import package.
		
		// protected - for this we have to extend class
		Test2 t2 = new Test2(); 
		System.out.println(t2.x);
		t2.m1();
		
		
	}
	
	

}
