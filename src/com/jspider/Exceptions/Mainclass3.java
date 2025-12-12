package com.jspider.Exceptions;


public class Mainclass3
{
    public static void test(int num) throws InterruptedException
    {
        System.out.println("test() starts..");

        Thread.sleep(num);

        System.out.println("test() ends..");
    }
    public static void main(String[] args) {
        System.out.println("Program Starts...");
        try {
            test(0);

        }
        catch (InterruptedException ex )
        {
            ex.printStackTrace();
        }

        System.out.println("Program ends...");
    }
}
