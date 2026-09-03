package day6;
/*
 * 1) Declare an array
 * 2) Add values to array
 * 3) Find length of an array
 * 4) Read single value from an array
 * 5) Read multiple values from an array
 * */
public class OneDimentionalArray {

	public static void main(String[] args) 
	{
//		1) Declare an array
		
		// Approach 1
		int a[] = new int[5];
		
//		2) Add values to array
		a[0] = 100;
		a[1] = 200;
		a[2] = 300;
		a[3] = 400;
		a[4] = 500;
		
		// Approach 2
		int b[] = {100, 200, 300, 400, 500, 600};
		
		// 3) Find length of an array
		
		System.out.println(a.length);
		System.out.println(b.length);
		
//		4) Read single value from an array
		
		System.out.println(a[0]);
		
//		5) Read multiple values from an array
		int sum = 0;
		for(int i=0; i<a.length; i++)
		{
			System.out.println(a[i]);
			// sum of array elements
			
			sum = sum + a[i];
		}
		System.out.println(sum);
		
		// using enhanced for loop/ for each loop
		System.out.println("============ enhanced for loop ============");
		int sumx = 0;
		for(int x: a)
		{
//			System.out.println(x);
			sumx = sumx +x;
		}
		System.out.println(sumx);
	}
}
