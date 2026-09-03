package day8;

import java.util.Arrays;

public class StringMethods {

    public static void main(String[] args)
    {
        String s = "welcome";
//        String st = new String("welcome"); // it will work

        // length() - returns length of a string (number of characters)
        String st1 = "welcome";
        int l = st1.length();
        System.out.println(l);
        System.out.println("welcome".length());

        // concat() - joining two strings
        String s1 = "welcome";
        String s2 = "to java";

        System.out.println(s1.concat(s2)); // welcometo java
        String s3 = "selenium";

        System.out.println(s1 + s2 + s3); // welcometo javaselenium
        System.out.println(s1.concat(s2).concat(s3)); // welcometo javaselenium
        System.out.println("welcome".concat("to java")); // welcometo java

        // trim() - remove spaces from right and left side
        s = "  welcome  ";
        System.out.println("Before trimming... " + s.length());
        System.out.println(s);
        System.out.println(s.trim());
        System.out.println("After trimming... " + s.trim().length());
        
        // charAt() - returns a character from a string based on index
        s = "welcome";
        System.out.println(s.charAt(3));
        System.out.println(s.charAt(0));

        // contains() - returns true/false
        // checks string is the part of the string or not
        System.out.println(s.contains("wel")); // true
        System.out.println(s.contains("come")); // true
        System.out.println(s.contains("Wel")); // false
        System.out.println(s.contains("Come")); // false
        System.out.println(s.contains("wce")); // false

        // equals(), equalsIgnoreCase() - compare strings
        String s4 = "welcome";
        String s5 = "welcome";
        System.out.println(s4 == s5); // true
        System.out.println(s4.equals(s5)); // true
        System.out.println(s4.equals("Welcome")); // false
        System.out.println(s4.equalsIgnoreCase("Welcome")); // true

        // replace() - replace single/multiple(sequence) of characters in a string
        s = "welcometo javaselenium welcometo java selenium python C#";

        System.out.println(s.replace('e', 'X'));
        System.out.println(s.replace("selenium", "playwrite"));

        // substring() - extract substring from the main string
        // starting index -
        // ending index - 1 => for ending index we will start count from 1
        s = "Selenium";
        System.out.println(s.substring(1, 5)); // elen
        System.out.println(s.substring(0, 3)); // Sel
        
        // toUpperCase(), toLowerCase()
        s = "Welcome";
        System.out.println(s.toUpperCase()); // WELCOME
        System.out.println(s.toLowerCase()); // welcome

        // split() - split the string into multiple parts based on delimiter
        s = "abc@gmail.com";
        String a[] = s.split("@");
        System.out.println(a[0]); // abc
        System.out.println(a[1]); // gmail.com
        System.out.println(Arrays.toString(a)); // [abc, gmail.com]

        // ex1
        String amount = "$15,20,55";
        System.out.println(amount.replace("$", "")); // 15,20,55
        System.out.println(amount.replace("$", "").replace(",", "")); // 152055

        // ex2
        s = "abc,123@xyz";
        String arr1[] = s.split(",");
        System.out.println(Arrays.toString(arr1)); // [abc, 123@xyz]
        String arr2[] = arr1[1].split("@");
        System.out.println(Arrays.toString(arr2)); // [123, xyz]

        System.out.println(arr1[0]); // abc
        System.out.println(arr2[0]); // 123
        System.out.println(arr2[1]); // xyz

        // ex3
        s = "abc 123";
        String arr[] = s.split(" ");
        System.out.println(Arrays.toString(arr)); // [abc, 123]

        s = "abc 123 xyz";
        String ar[] = s.split(" ");
        System.out.println(Arrays.toString(ar)); // [abc, 123, xyz]

        // ex4
        String name = "John Kenedy";
        System.out.println(name.contains("john")); // false
        System.out.println(name.replace('J', 'j').contains("john"));
        System.out.println(name.toLowerCase().contains("john"));
    }
}