package day7;

public class FindLargestNumberInArray {

    public static void main(String[] args) {

        int a[] = {20, 30, 50, 10, 25, 11, 17};

        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        System.out.println("Maximum is " + max);

        int min = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
            }
        }
        System.out.println("Minimum is " + min);
    }
}