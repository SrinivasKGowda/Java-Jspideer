package com.jspider.ExceptionHandling;

public class Program3 {
    public static  void div(int a,int b){
        int res = 0;
        System.out.println("a : "+a+" b: "+b);
        try
        {
            res = a/b;
        }
        catch (ArithmeticException ex)
        {
            System.out.println("ArithmeticException Handled");
            ex.printStackTrace();
        }
        System.out.println("res :"+res);

    }
    public static void main(String[] args) {
        System.out.println("Program starts..");
        div(25,0);

        System.out.println("Program ends..");
    }
}
