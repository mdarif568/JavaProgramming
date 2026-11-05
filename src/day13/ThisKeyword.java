package day13;

public class ThisKeyword {
	
	int x, y;   // class variable/instance variable
	
	/*ThisKeyword(int x, int y)
	{
//		x=x;	// this will confuse the constructor which one is class variable and which one is local variable.
		this.x=x;
		this.y=y;
	}*/
	
	void setData(int x, int y)
	{
		this.x=x;
		this.y=y;
	}
	
	void display()
	{
		System.out.println(x);
		System.out.println(y);
	}
	
	
	

	public static void main(String[] args) {

		ThisKeyword tk = new ThisKeyword();
		tk.setData(100, 2000);
		tk.display();
		

	}

}
