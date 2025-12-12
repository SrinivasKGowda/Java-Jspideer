package com.jspider.Map;
import java.util.HashMap;
import java.util.Hashtable;

public class HashMapDemo
{
    public static void main(String[] args) {
        System.out.println("Program starts..");

        HashMap<Integer,String> h1 = new HashMap<>();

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
