package day19;

// A b = (C) d;

public class TypeCastingObjects3 {

    public static void main(String[] args) {

        //Ex1:
        //Object o = new String("welcome");
        //StringBuffer sb = (StringBuffer) o;   //Rule1-yes  Rule2-yes  Rule3-failed

        //Ex2:
        //String s = new String("welcome");
        //StringBuffer sb = (StringBuffer) s;   //Rule1-failed

        //Ex3:
        //Object o = new String("welcome");
        //StringBuffer sb = (StringBuffer) o;   //Rule1-yes  Rule2-yes  Rules3-failed

        //Ex4:
        //Object o = new String("welcome");
        //StringBuffer sb = (String) o;   //Rule1-passed  Rule2-failed

        //Ex5:
        //String s = new String("welcome");
        //StringBuffer sb = (String) s;   //Rule1-passed  Rule2-failed

        //Ex6:
        //Object o = new String("welcome");
        //StringBuffer sb = (StringBuffer) o;   //Rule1-passed  Rule2-passed  Rule3-failed

        //Ex7:
        Object o = new String("welcome");
        String s = (String) o;   //Rule1-passed  Rule2-passed  Rule3-passed

        System.out.println(s);
    }
}