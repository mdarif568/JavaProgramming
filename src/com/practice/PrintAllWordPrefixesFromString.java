package com.practice;

public class PrintAllWordPrefixesFromString {

	public static void main(String[] args) {
		
		String str = "i am learning java";
		String word[] = str.split(" ");
		for(int i=0; i<word.length; i++)
		{
			for(int j=0; j<=i; j++)
			{
				System.out.print(word[j] + " ");
			}
			System.out.println();
		}

	}

}
