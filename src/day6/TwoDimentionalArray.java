package day6;
/*1) Declare an array
* 2) Add values to array
* 3) Find length of an array
* 4) Read single value from an array
* 5) Read multiple values from an array
* */

public class TwoDimentionalArray {

	public static void main(String[] args) 
	{
		// Declare
		/*
		int a[][] = new int[3][2];
//		int []a[] = new int[3][2];
//		int [][]a = new int[3][2];
		
		
		// Add values
		
		// Approach 1
		a[0][0] = 100;
		a[0][1] = 200;
		
		a[1][0] = 300;
		a[1][1] = 400;
		
		a[2][0] = 500;
		a[2][1] = 600;
		*/
		
		// Approach 2
//		int a[][] = {
//				{100, 200}, 
//				{300, 400}, 
//				{500, 600}
//				};
		
		// Find size of an array
//		System.out.println("Length of rows " + a.length);
//		System.out.println("Length of comumns " + a[0].length);
		
		// Read single value in an array
//		System.out.println(a[0][1]);
//		System.out.println(a[2][1]);
		
		// Read all values in an array
		// simple for loop
		/*for(int r=0; r<a.length; r++) 
		{
			for(int c=0; c<a[r].length; c++)
			{
				System.out.print(a[r][c]+ " ");
			}
			System.out.println();
		}      */
		
		
		// enhanced for loop/ for each loop
		/*for(int arr[]:a)
		{
			for(int x:arr)
			{
				System.out.print(x+ " ");
			}
			System.out.println();
		}*/
		
		
		// Find the all element in an array
		/*int sum = 0;
		for(int r=0; r<a.length;r++)
		{
			for(int c=0; c<a[r].length;c++)
			{
				sum = sum + a[r][c];
			}
		}
		System.out.println(sum);
		
		*/
		// find even and odd in an array
		int even = 0;
		int odd = 0;
		int a[] = {1,2,3,4,5,6,7,8};
		for(int i=0; i<=a.length-1; i++)
		{
			if(a[i]%2==0)
			{
				even++;
			}
			else
			{
				odd++;
			}
		}
		System.out.println("even = " + even);
		System.out.println("odd = " + odd);
		
		// Find an element in an array
		int search_element = 6;
		for(int i=0; i<a.length; i++)
		{
			if(a[i]==search_element)
			{
				System.out.println("Element found");
				break;
			}
			// no need to have else block
		}
		
		
		
		

	}

}
