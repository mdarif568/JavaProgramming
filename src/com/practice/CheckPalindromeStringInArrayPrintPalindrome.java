package com.practice;

public class CheckPalindromeStringInArrayPrintPalindrome {

	public static void main(String[] args) {
		
		String str[] = {"rajeev", "nayan", "singh"};
		for(String word:str)
		{
			String rev = "";
			for(int i=word.length()-1; i>=0; i--)
			{
				rev = rev + word.charAt(i);
			}
			if(word.equals(rev))
			{
				System.out.println(word);
			}
		}

	}

}
