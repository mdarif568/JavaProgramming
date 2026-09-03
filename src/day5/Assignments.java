package day5;

// reverse a number
// palindrom number   input = 121 output = 121
// count number of digits in a number
// count even and odd numbers in a digits
// find sum of digits in a number
public class Assignments {

	public static void main(String[] args) 
	{
		int num = 5677812;
		int rev = 0;
		while(num != 0)
		{
			rev = rev*10 + num%10;
			num = num/10;
		}
		System.out.println("The reverse number is: " +rev);
	}

}
