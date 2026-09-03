package day19;

// Upcasting - converting values from smaller to larger

//int--->long
//float--->double

// Downcasting - converting values from larger to smaller

// long--->int
//double--->float


public class TypeCastingConcept {

	public static void main(String[] args) {
		
		// upcasting - smaller to larger
		
		/*int intvalue = 100;
		long longvalue = intvalue;
		System.out.println(longvalue);
		*/
		
		/*float floatvalue = 10.5F;
		double doublevalue = floatvalue;
		System.out.println(doublevalue);
		*/
		
		
		// downcasting - larger to smaller
		
		/*long longvalue = 10000;
		int intvalue = (int)longvalue;
		System.out.println(intvalue);
		*/
		
		/*double doublevalue = 125.55;
		float floatvalue = (float)doublevalue;
		System.out.println(floatvalue);
		*/
		
		//Example1
		/*int i = 100;
		double d=i;
		System.out.println(d);
		*/
		
		//Example2
		double d=10.5;
		int intvalue =(int)d; //downcasting
		System.out.println(intvalue);
		
		
		
		

	}

}
