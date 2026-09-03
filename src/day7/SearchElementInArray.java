package day7;

public class SearchElementInArray {

	public static void main(String[] args) 
	{
		int a[] = {100, 200, 300, 400, 500, 600};
		int search_element =600;
		
		
		boolean status = false;
		// normal for loop
		/*for(int i=0; i<a.length; i++)
		{
			if(a[i]==search_element)
			{
				System.out.println("Element found");
				status = true;
				break;
			}
		}
		*/
		
		//enhanced for loop
		for(int x:a) 
		{
			if(x==search_element) 
			{
				System.out.println("Element found");
				status = true;
				break;
			}
		}
		
		if(status!=true)
		{
			System.out.println("Element not found");
		}
		

	}

}
