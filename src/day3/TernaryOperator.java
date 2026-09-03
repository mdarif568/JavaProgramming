package day3;

public class TernaryOperator {

	public static void main(String[] args) 
	{
		// var = exp ? result1 : result2;
		// if expression is true then result1 will be assigned to variable otherwise result2.
		
		// Example 1
//		int a=100, b=200;
		
//		int x= (a<b) ? a : b;
//		
//		System.out.println(x);
		
		// Example 2
		
//		int x=(1==1) ? 100 : 200;   //returns true
//		System.out.println(x);     // 100
		
//		int x=(1==2) ? 100: 200;   // returns false
//		System.out.println(x);     // 200
		
		// Example 3
		int person_age = 18;
		String res = (person_age>=18) ? "Eligible" : "Not Eligible";
		System.out.println(res);
		
		// swapping 2 numbers without any third variable
		int a= 10, b=20;
		
		a = a + b;   // a= 10 + 20 = 30
		b = a - b;   // b= 30 - 20 = 10
		a = a - b;   // a= 30 - 10 = 20
		
		System.out.println("a = " + a +" and " + " b = "+b);
		
		

	}

}
