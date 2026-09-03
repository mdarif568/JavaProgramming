package day7;

import java.util.Arrays;

public class SortingString {

	public static void main(String[] args) 
	{
		char c[] = {'D', 'C', 'A', 'B'};
		System.out.println("Before sorting......" + Arrays.toString(c));
		
		Arrays.sort(c);
		
		System.out.println("After sorting......." + Arrays.toString(c));
		
		
		
		String s[] = {"Ibrahim", "Noor", "Islam", "Arif", "Salam"};
		System.out.println("Before sorting......" + Arrays.toString(s));
		
		Arrays.sort(s);
		
		System.out.println("After sorting......" + Arrays.toString(s));
		

	}

}
