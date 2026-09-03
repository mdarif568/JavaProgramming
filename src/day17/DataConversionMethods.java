package day17;

public class DataConversionMethods {

	public static void main(String[] args) 
	{
		// String--> int 
		/*
		String s ="welcome";
		Integer.parseInt(s);  // it will through number format exception because s is string
		*/
		/*
		String s1="10";
		String s2="20";
		System.out.println(s1+s2);  // It will concatenate the numbers side by side 
		
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));  // output 30
		*/
		
		/*
		// String--> double
		String s1="10.5";
		String s2="20.5";
		
		System.out.println(Double.parseDouble(s1)+Double.parseDouble(s2));
		*/
		
		/*
		// String--> boolean
		String s="selenium";  // other than true, if we pass any string it will return false
		System.out.println(Boolean.parseBoolean(s));  // output false
		*/
		
		
		// int, double, boolean, char --> string
		int a = 10;
		double d=10.5;
		boolean b=false;
		char c = 'A';
		
		String s = String.valueOf(a);
		System.out.println(s);
		
		s = String.valueOf(d);
		System.out.println(s);
		
		s = String.valueOf(b);
		System.out.println(s);
		
		s = String.valueOf(c);
		System.out.println(s);
		
		
		
		
		

	}

}
