package day4;

public class LargestOf3Numbers {

	public static void main(String[] args) 
	{
//		int a=210, b=200, c=30;
		// if a>b && a>c  --> a is largest
		//    b>c && b>a  --> b is largest
		//    c>a && c>b  --> c is largest
		
		/*if(a>b && a>c)
		{
			System.out.println("a is the largest");
		}
		else if(b>c && b>a)
		{
			System.out.println("b is the largest");
		}
		else
		{
			System.out.println("c is the largest");
		}*/
		
		
		// Nested if else
		/*if(1==2)
		{
			System.out.println("abc");
			
		}
		else
		{
			System.out.println("xyz");
		}
		
		
		if(true)
		{
			System.out.println("abc");
			
		}
		else
		{
			System.out.println("xyz");
		}*/

	/*	if(true)
		{
			if(true)
			{
				System.out.println("abc");
			}
			else
			{
				System.out.println("xyz");
			}
		}
		else
		{
			System.out.println("123");
		}*/
		
		
		/*
		//smallest of 3 numbers
		int a=100, b=200, c=30;
		if(a<b && a<c)
		{
			System.out.println("a is smallest");
		}
		else if(b<c && b<a)
		{
			System.out.println("b is smallest");
		}
		else
		{
			System.out.println("c is smallest");
		}*/
		
		// Largest of 2 numbers using if else
		/*int num1 = 20, num2 = 10;
		
		if(num1>num2)
		{
			System.out.println("num1 is greatest");
		}
		else
		{
			System.out.println("num2 is greatest");
		}*/
		
		
		
		// Largest of 2 numbers using ternary operator
		int a = 110, b=20;
		int x= (a>b) ? a:b;
		System.out.println(x);
		
		

	}

}
