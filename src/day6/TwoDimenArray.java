package day6;

public class TwoDimenArray {

    public static void main(String[] args) {

        // ===============================
        // 1. Two Dimensional Array - Approach 2
        // ===============================

        int a[][] = {
                {100, 200},
                {300, 400},
                {500, 600}
        };

        // Find size of array
        System.out.println("Length of rows: " + a.length);
        System.out.println("Length of columns: " + a[0].length);

        // Read single value
        System.out.println("Single value a[2][1]: " + a[2][1]);

        // ===============================
        // 2. Print 2D Array (Normal For Loop)
        // ===============================

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        // ===============================
        // 3. Print 2D Array (Enhanced For Loop)
        // ===============================

        for (int arr[] : a) {
            for (int x : arr) {
                System.out.print(x + " ");
            }
            System.out.println();
        }

        // ===============================
        // 4. Sum of 1D Array
        // ===============================

        int b[] = {100, 200, 300, 400, 500, 600};
        int sum = 0;

        for (int i = 0; i < b.length; i++) {
            sum = sum + b[i];
        }

        System.out.println("Sum of all elements of array b is: " + sum);

        // ===============================
        // 5. Sum of 2D Array
        // ===============================

        int c[][] = {
                {100, 200},
                {300, 400},
                {500, 600}
        };

        int sumc = 0;

        for (int i = 0; i < c.length; i++) {
            for (int j = 0; j < c[i].length; j++) {
                sumc = sumc + c[i][j];
            }
        }

        System.out.println("Sum of two dimensional array: " + sumc);

        // ===============================
        // 6. Find Even and Odd Numbers
        // ===============================

        int arr[] = {1, 2, 3, 4, 5, 6};
        int even = 0;
        int odd = 0;

        for (int x : arr) {
            if (x % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even count: " + even);
        System.out.println("Odd count: " + odd);

        // ===============================
        // 7. Find Prime Numbers in Array
        // ===============================

        System.out.println("Prime numbers in array:");

        for (int i = 0; i < arr.length; i++) {

            int num = arr[i];
            boolean isPrime = true;

            if (num <= 1) {
                isPrime = false;
            } else {
                for (int j = 2; j <= num / 2; j++) {
                    if (num % j == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
            }
        }

    }
}