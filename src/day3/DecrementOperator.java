package day3;

public class DecrementOperator {

	public static void main(String[] args) {
		int a = 10;

        a--;                 // a = a - 1
        System.out.println(a);   // 9

        int b = 100;
        int res = --b;       // pre-decrement

        System.out.println(res); // 99
        System.out.println(b);   // 99

	}

}
