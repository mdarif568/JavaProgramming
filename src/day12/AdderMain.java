package day12;

public class AdderMain {

	public static void main(String[] args) {
		
		Adder add = new Adder();
		add.sum();  //1
		
		add.sum(100, 200);  //2
		
		add.sum(10.5, 15);  //4
		
		add.sum(10, 10.5);  //3
		
		add.sum(10, 20, 30);  //5
		

	}

}
