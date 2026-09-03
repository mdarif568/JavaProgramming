package day7;

import java.util.Arrays;

public class SortingElementsInArray {

	public static void main(String[] args) 
	{
		int a[] = {100,500,200,600,300,200};
		
		System.out.println("Before sorting");
		System.out.println(Arrays.toString(a));
		
		Arrays.sort(a);
		
		System.out.println("After sorting");
		System.out.println(Arrays.toString(a));
	}

}
