package day5;

public class WhileLoopDemo {

	public static void main(String[] args) 
	{
		/*
		 * initialization
		 * while(condition)
		 * {
		 * statements;
		 * inc/dec
		 * }*/
		
		// Example 1: print 1 ..... 10
		/*int i=1;
		while(i<=10)
		{
			System.out.println(i);
			i++;
		}*/
		
		
		// Example 2: print Hello 10 times
		/*int i=1;
		while(i<=10)
		{
			System.out.println("Hello");
			i++;
		}*/
		
		
		//Example 3: print even number between 1 to 10
		int i=1;
		while(i<=10)
		{
			if(i%2==0)
			{
				System.out.println(i + " is even" );
			}
			else
			{
				System.out.println(i + " is odd");
			}
			i++;
		}
		
		
		// Approach 1
	/*	int i=2;
		while(i<=10) 
		{
			System.out.println(i);
			i+=2;    // i = i+2;
		}*/
		
		
		// Approach 2
				/*int i=1;
				while(i<=10) 
				{
					if(i%2==0)
					{
					System.out.println(i);
					}
					i++;    // i = i+2;
				}*/

	}

}
