package com.jspider.p1;

public class Demo {
    public static void main(String[] args) {
        System.out.println("Program starts...");
    Sample s1 = new Sample();
    System.out.println("s1.v1 : "+s1.v1);
    s1.test1();

    System.out.println("s1.v2 : "+s1.v2);
    s1.test2();

    System.out.println("s1.v3 : "+s1.v3);
    s1.test3();

    System.out.println("Program ends...");
   /* System.out.println("s1.v4 : "+s1.v4);
    s1.test4();  we can not access peivate access specifiers*/
}
}