package com.jspider.Exceptions;

public class Mainclass
{
    public static  void test(int num)
    {
        System.out.println("test() starts..");
        int res=0;
        int a1[] = {10,20,30,40,50};
        try
        {
            res = 100/num;
            System.out.println(a1[res]);
        }
        catch (ArithmeticException ex)
        {
            System.out.println("ArithmeticException Handeld");
        }
        catch( ArrayIndexOutOfBoundsException ex)
        {
            System.out.println("ArrayIndexOutOfBoundsException handeld");
        }
        System.out.println("res : "+res);


        System.out.println("test() ends..");

    }
    public static void main(String[] args) {
        System.out.println("Program Starts...");
        test(2);
        System.out.println("Program ends..");
    }
}
