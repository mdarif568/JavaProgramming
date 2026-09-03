package day7;

public class FindDuplicatesInArray {

	public static void main(String[] args) 
	{
		int a[] = {100, 200, 100, 400, 100, 100, 200, 100};
		int count=0;
		int value = 100;
		
		/*for(int i=0; i<a.length; i++)
		{
			if(a[i]==value)
			{
				count++;
			}
		}*/
		
		
		// enhanced for loop
		for(int x:a)
		{
			if(x==value)
			{
				count++;
			}
		}
		
		System.out.println(count);

	}

}
