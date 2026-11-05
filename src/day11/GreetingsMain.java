package day11;

public class GreetingsMain {

	public static void main(String[] args) {
		
		Greetings gr = new Greetings();
		gr.m1(); //1
		
		String s = gr.m2();
		System.out.println(s);  //2
		
		gr.m3("Arif");  //3
		
		String str = gr.m4("John");
		System.out.println(str);
		
		

	}
}
