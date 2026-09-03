package day7;

public class MissingNumberInArray {

    public static void main(String[] args) {

        // Array should not have duplicates
        // No need to arrange array
        // Values should be in range

        int a[] = {1, 2, 3, 4, 5, 6, 8, 9, 10};

        int sum1 = 0;
        for (int i = 0; i < a.length; i++) {
            sum1 = sum1 + a[i];
        }
        System.out.println("Sum of element in array " + sum1);

        int sum2 = 0;
        for (int j = 1; j <= 10; j++) {
            sum2 = sum2 + j;
        }
        System.out.println("Sum of element in range " + sum2);

        System.out.println("Missing number is " + (sum2 - sum1));
    }
}