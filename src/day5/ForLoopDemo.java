package day5;

public class ForLoopDemo {

	public static void main(String[] args) 
	{
		// print 1.....10
		for(int i=1; i<=10; i++)
		{
			System.out.println(i);
		}
		
		//1........10 even number
		for(int i=2; i<=10; i=i+2)
		{
			System.out.println(i);
		}
		
		
		/*
		 * 1............10
		 * 1 odd
		 * 2 even
		 * .
		 * .
		 * .
		 * 10 even*/
		
		for(int i=1; i<=10; i++)
		{
			if(i%2==0)
			{
				System.out.println(i +" even");
			}
			else
			{
				System.out.println(i+" odd");
			}
		}
		
		
		// 1...........10 in descending order
		
		for(int i=10; i>0; i--) 
		{
			System.out.println(i);
		}
		
	}

}
