package day7;

import java.util.Scanner;

public class TakingInputFromKeyboard {

	public static void main(String[] args) 
	{
try (//		System.out.println("enter a number");
		Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter your city: ");
			String s = sc.next();
			System.out.println("Your city is " + s);
		}
		
//		System.out.println("enter a double");
//		double d = sc.nextDouble();
//		System.out.println("the double is " + d);


	}

}
