package day7;

import java.util.Scanner;

public class TakingMultipleNumberFromKeyboard {

	public static void main(String[] args) 
	{
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter first number ");
			int num1 = sc.nextInt();
			
			System.out.println("Enter second number ");
			int num2 = sc.nextInt();
			
			System.out.println(num1 + num2);
		}
		

	}

}
