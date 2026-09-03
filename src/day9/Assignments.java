package day9;

/*
 * 1 Check string is palindrome or not
 * 2 Remove Junk or Special characters in a string 
 * 3 How to remove White spaces from a string
 * 4 Count occurances of a character in a string aabbccaaaabababaccaaaba 
 * 5 Count words in a String - welcome to java selenium */
public class Assignments {

	public static void main(String[] args) 
	{
		// 1 Check string is palindrome or not
		/*String s = "madam";
		String rev = "";
		
		for(int i = s.length()-1; i>=0; i--)
		{
			rev = rev + s.charAt(i);
		}
		System.out.println(rev);
		if(s.equals(rev)) 
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not Palindrome");
		} */
		
		
		// 2 Remove Junk or Special characters in a string 
		/*String s = "w#%&el___co()m^e";
		
		System.out.println(s.replace("#%&", "").replace("___", "").replace("()", "").replace("^", ""));
		*/
		
		
		// 3 How to remove White spaces from a string
		/*String s = "    welcome     ";
		System.out.println(s);
		System.out.println(s.trim());
		*/
		
		
		// 4 Count occurances of a character in a string aabbccaaaabababaccaaaba 
		String s = "aabbccaaaabababaccaaaba";
		int counta = 0;
		int countb = 0;
		int countc = 0;
		System.out.println(s.length());
		
		for(int i = 0; i<s.length(); i++)
		{
			if(s.charAt(i)=='a')
			{
				counta++;
			}
			else if(s.charAt(i)=='b')
			{
				countb++;
			}
			else
			{
				countc++;
			}
		}
		System.out.println(counta);
		System.out.println(countb);
		System.out.println(countc);
		
		
		
		// 5 Count words in a String - welcome to java selenium 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
