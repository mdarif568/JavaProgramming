package day7;

import java.util.Arrays;
import java.util.Scanner;

public class ReadingAndWritingDataIntoArray {

    public static void main(String[] args)
    {
        int a[] = new int[5];

        for(int i = 0; i < a.length; i++)
        {
            System.out.println("Enter a value for the position " + i);
            try (Scanner sc = new Scanner(System.in)) {
                a[i] = sc.nextInt();
            }
        }

        System.out.println("Printing array........ " + Arrays.toString(a));
    }
}
