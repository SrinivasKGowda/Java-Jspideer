package com.jspider.Strings;

public class Mainclass {
    public static void main(String[] args) {
        System.out.println("program Starts..");
        String s1 = new String("hello");
        String s2 = new String("world");
        String s3 = new String("hello");
        String s4 = new String("HELLO");
        String s5 = "bye";

        int h1 = s1.hashCode();
        System.out.println("h1 : "+h1);

        int h2 = s2.hashCode();
        System.out.println("h2 : "+h2);

        int h3 = s3.hashCode();
        System.out.println("h3 : "+h3);

        int h4 = s4.hashCode();
        System.out.println("h4 : "+h4);

        int h5 = s5.hashCode();
        System.out.println("h5 : "+h5);

        System.out.println(s1.toString());

        System.out.println(s2.toString());

        System.out.println(s3.toString());

        System.out.println(s4.toString());

        System.out.println(s5.toString());

        boolean b1 = s1.equals(s2);
        System.out.println("b1 :"+b1);

        boolean b2 = s1.equals(s3);//compares the string value char by char
        System.out.println("b2 :"+b2);

        boolean b3 = s2.equals(s4);
        System.out.println("b3 :"+b3);

        boolean b4 = s1 == s3;
        System.out.println("b4 : "+b4);
        System.out.println();//compares the address of object

        System.out.println("program Ends..");
    }
}
