package com.jspider.ExceptionHandling;

import java.util.Scanner;

public class Program2 {
    public static  void div(int a,int b){
        int res = 0;
        System.out.println("a : "+a+" b: "+b);
        res = a/b;
        System.out.println("res :"+res);

    }
    public static void main(String[] args) {
        System.out.println("Program starts..");
         div(25,5);

        System.out.println("Program ends..");
    }
}
