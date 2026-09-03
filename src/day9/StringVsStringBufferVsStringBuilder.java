package day9;

public class StringVsStringBufferVsStringBuilder {

	public static void main(String[] args) 
	{
		// String - Immutable
		String s = new String("welcome");
		s.concat("to java");
		System.out.println(s);  // s value is not changed. Any method cannot change s
		
		
		// StringBuffer - Mutable - can be changed
		StringBuffer sbf = new StringBuffer("welcome");
		sbf.append("to java");
		System.out.println(sbf);  // sbf value is changed by append method. Mutable
		
		
		//StringBuilder - Mutable - can be changed
		StringBuilder sbd = new StringBuilder("welcome");
		sbd.append("to java");
		System.out.println(sbd);  // sbd value is changed by append method. Mutable
		

	}

}
