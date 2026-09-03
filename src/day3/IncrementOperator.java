package day3;

public class IncrementOperator {

	public static void main(String[] args) 
	{
		// ++ is called increment operator
		
		// case 1 
		/*
		int a=10;
		System.out.println(a);       // 10
		
		a++;                         // a=a+1
		System.out.println(a);       // 11
		*/
		
		// case 2 - post increment
		/*int a=10;
		int res  = a++;
		System.out.println(res);     //10  ---> because it assign first then increment.
		System.out.println(a);
		*/
		
		// case 3 - pre increment
		int a=10;
		int res = ++a;
		System.out.println(res); // 11 ---> because it increment first then assign.
		System.out.println(a);   // 11
		
		
		

	}

}
