package day10;

public class EmployeeMain {

	public static void main(String[] args) 
	{
		Employee emp1 = new Employee();
		emp1.eid=101;
		emp1.ename="Smith";
		emp1.job="Manager";
		emp1.sal=50000;
		emp1.display();
		
		Employee emp2 = new Employee();
		emp2.eid=102;
		emp2.ename="John";
		emp2.job="Accountant";
		emp2.sal=45000;
		emp2.display();

	}

}
