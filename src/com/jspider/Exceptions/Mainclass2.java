package com.jspider.Exceptions;

public class Mainclass2
{
    public  static  void  test(int num)
    {
        System.out.println("test() starts");
        int res = 0;
        int a1[] = {10,20,30,40,50};
        try
        {
            res=100/num;
            System.out.println(a1[res]);
        }
        catch (Exception ex)
        {
            System.out.println("Exception Handeld");
            ex.printStackTrace();
        }
        finally {
            System.out.println("finally block executed");
        }
        System.out.println("test() ends");
    }
    public static void main(String[] args) {
        System.out.println("Program starts..");

        test(2);


        System.out.println("Program ends..");
    }
}
