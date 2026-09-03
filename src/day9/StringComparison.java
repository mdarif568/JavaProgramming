package day9;

public class StringComparison {

	public static void main(String[] args) 
	{
		// Case 1
		/*String s1= "welcome";
		String s2= "welcome";
		
		System.out.println(s1==s2);  //true
		System.out.println(s1.equals(s2));  //true
		*/
		
		
		// Case 2
		/*String s1 = new String("welcome");
		String s2 = new String("welcome");
		
		System.out.println(s1);
		System.out.println(s2);
		
		System.out.println(s1==s2);  //false         //use to compare the objects
		System.out.println(s1.equals(s2));  //true      //use compare values of objects
		// we will see these when we create an object through new keyword.
		*/
		
		
		// Case 3
		/*String s1 = "abc";
		String s2 = new String("abc");
		
		System.out.println(s1==s2);  //false      //s1 is not an object and s2 is another object
		System.out.println(s1.equals(s2));  //true     // values are same 
		*/
		
		
		// Case 4
		String s1 = "abc";
		String s2 = new String("abc");
		String s3 = s2;
		
		System.out.println(s1==s2);  //false
		System.out.println(s1.equals(s2));  //true
		
		System.out.println(s2==s3);  //true , bcoz objects are same/equal
		System.out.println(s2.equals(s3));  //true - objects are same then values are also same
		
		System.out.println(s1==s3);  //false
		System.out.println(s1.equals(s3));  //true
		
		
		
		
		
		
		
		
		

	}

}
