package com.jspider.Map;

import java.util.Hashtable;
import java.util.LinkedHashMap;

public class LinkedHashMapDemo
{
    public static void main(String[] args) {
        System.out.println("Program starts..");

        LinkedHashMap<Integer,String> h1 = new LinkedHashMap<>();

        h1.put(1,"a");
        h1.put(2,"b");
        h1.put(3,"c");
        System.out.println(h1.get(3));
        h1.put(3,"d");
        System.out.println(h1.get(3));
        h1.put(4,"e");
        h1.put(5,"a");

        System.out.println(h1);
        System.out.println(h1.get(25));
        h1.put(null,"a");
         h1.put(1,null);

        System.out.println("Program ends..");
    }
}
