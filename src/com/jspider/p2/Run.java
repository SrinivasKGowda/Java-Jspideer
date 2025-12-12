package com.jspider.p2;

import com.jspider.p1.Sample;

public class Run  extends Sample {
    public static void main(String[] args) {
        System.out.println("Program starts...");
        Sample s1 = new Sample();
        System.out.println("s1.v1 : "+s1.v1);
        s1.test1();

        Run r1 = new Run();
        System.out.println("r1.v2 : "+r1.v2);
        r1.test2();

        System.out.println("Program ends...");
    }
}
