package com.jspider.ExceptionHandling;
import java.util.Scanner;

public class Program1 {
    public static  int div(int a,int b){
        int res = 0;
        System.out.println("a : "+a+" b: "+b);
        res = a/b;
        System.out.println("res :"+res);
        return  res;
    }
    public static void main(String[] args) {
        System.out.println("Program starts..");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first Number");
        int a = sc.nextInt();
        System.out.println("enter second number");
        int b = sc.nextInt();
        System.out.println(div(a,b));

        System.out.println("Program ends..");
    }
}
