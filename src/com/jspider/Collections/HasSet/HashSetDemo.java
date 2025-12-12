package com.jspider.Collections.HasSet;

import java.util.HashSet;

public class HashSetDemo
{
    public static void main(String[] args) {
        System.out.println("<<<< Program starts..>>>>");
        HashSet<String> hs1 = new HashSet();

        hs1.add("Java");
        hs1.add("Python");
        hs1.add(null);
        hs1.add("JavaScript");
        hs1.add("C++");

        for (String s1 : hs1)
        {
            System.out.println(s1);
        }




        System.out.println("<<<< Program ends..>>>>");
    }
}
