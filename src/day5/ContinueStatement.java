package day5;

public class ContinueStatement {

	public static void main(String[] args) 
	{
		for(int i=1; i<=10; i++)
		{
//			if(i==5)   skipping 5
			if(i==3 || i==5 || i==9)   // skipping 3, 5, and 9
			{
				continue;
			}
			System.out.println(i);
			
		}
		
		
		for(int i=1; i<=10;i++)
		{
			if(i%2==0)
			{
				System.out.println(i + " is even number");
			}
			else
			{
				System.out.println(i + " is odd number");
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
