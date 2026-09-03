package day6;

public class SingleDimenArray {

    public static void main(String[] args) {

        // Declaration – Approach 1
        int a[] = new int[5];

        a[0] = 100;
        a[1] = 200;
        a[2] = 300;
        a[3] = 400;
        a[4] = 500;

        for (int i = 0; i < a.length; i++) {
            System.out.println(i + " " + a[i]);
        }

        // Approach 2 – Declaration + assignment
        int b[] = {100, 200, 300, 400, 500, 600};

        System.out.println("Length of the array: " + b.length);

        // Normal for loop
        for (int i = 0; i < b.length; i++) {
            System.out.println(i + " " + b[i]);
        }

        // Enhanced for loop
        for (int x : b) {
            System.out.println(x);
        }
    }
}