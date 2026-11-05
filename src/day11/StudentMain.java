package day11;

public class StudentMain {

	public static void main(String[] args) {
		
		//1) Storing data into variable using object reference variables
//		Student stud = new Student();
		/*
		stud.sid=101;
		stud.sname="John";
		stud.grade='A';
		stud.printStudentData();
		*/
		
		//2 Storing data into variable using method
//		stud.setStudentData(102, "David", 'A');
//		stud.printStudentData();
		
		//3 Storing data into variable using Constructor
		Student stud = new Student(103, "Smith", 'A');
		stud.printStudentData();

	}

}
