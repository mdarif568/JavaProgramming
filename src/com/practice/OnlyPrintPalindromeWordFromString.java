package com.practice;

public class OnlyPrintPalindromeWordFromString {

	public static void main(String[] args) {
		
		String str = "rajeev nayan singh";
		String word[] = str.split(" ");
		
		for(String words:word)
		{
			String rev = "";
			for(int i=words.length()-1; i>=0; i--)
			{
				rev = rev + words.charAt(i);
			}
			if(words.equals(rev))
			{
				System.out.println(words);
			}
		}

	}

}
