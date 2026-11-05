package com.practice;

public class ReverseOnlyJavaInString {

	public static void main(String[] args) {
		
		String str = "I am learning java and practicing selenium with java";
		String word[] = str.split(" ");
		
		for(int i=0; i<word.length; i++)
		{
			if(word[i].equals("java"))
			{
				for(int j=word[i].length()-1; j>=0; j--)
				{
					System.out.print(word[i].charAt(j));
				}
			}
			else
			{
				System.out.print(word[i]);
			}
			System.out.print(" ");
		}

	}

}
