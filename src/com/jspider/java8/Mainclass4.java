package com.jspider.java8;

import java.util.function.Predicate;

public class Mainclass4 {
    public static void main(String[] args) {
        System.out.println("Program starts...");
        Predicate<Integer> p1 = (Integer num1 )-> {
            boolean res = false;
            if(num1 %2==0)
            {
                res = true;
            }
            return  res;
        };

        System.out.println("Program ends...");
    }
}
