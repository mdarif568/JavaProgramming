package day9;

public class ReverseString {

    public static void main(String[] args)
    {
        // Approach 1 - length(), charAt()
        /*
        String s = "selenium";
        String rev = "";

        for(int i = s.length() - 1; i >= 0; i--)
        {
            rev = rev + s.charAt(i);
        }
        System.out.println("Reverse string is " + rev);
        */

        // Approach 2 - by converting string to char array type
        /*
        String s = "welcome";
        String rev = "";
        char a[] = s.toCharArray();

        for(int i = a.length - 1; i >= 0; i--)
        {
            rev = rev + a[i];
        }
        System.out.println("Reversed string is " + rev);
        */

        // Approach 3 - using StringBuffer class
        /*
        StringBuffer sb = new StringBuffer("welcome");
        System.out.println(sb.reverse());
        */

        // Approach 4 - using StringBuilder class
        StringBuilder sb = new StringBuilder("selenium");
        System.out.println(sb.reverse());
    }
}