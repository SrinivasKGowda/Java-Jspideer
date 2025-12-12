package com.jspider.StringBuffer;

public class Mainclass3
{
    public static void main(String[] args) {


        StringBuilder sb1 = new  StringBuilder ("Hello");
        int  h1 = sb1.hashCode();
        StringBuilder  sb2 = new  StringBuilder ("Hello");
        int h2 = sb2.hashCode();

        System.out.println("h1 : "+h1);
        System.out.println("h2 : "+h2);

        String str1  =sb1.toString();
        System.out.println("str1 : "+str1);

        boolean b1 = sb1 == sb2;
        System.out.println("b1 : "+b1);

        boolean b2 = sb1.equals(sb2);
        System.out.println("b2 : "+b2);
    }

}
