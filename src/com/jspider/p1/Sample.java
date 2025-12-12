package com.jspider.p1;

public class Sample {
    public     int     v1 = 100;
    protected  double  v2 = 20.5;
               long    v3 = 664664678l;
    private    String  v4 = "Hello";

    public  void test1()
    {
        System.out.println("This is public-test1() of Sample");
    }
    public  void test2()
    {
        System.out.println("This is  protected-test2() of Sample");
    }
    public  void test3()
    {
        System.out.println("This is  pkg-level-test3() of Sample");
    }
    public  void test4()
    {
        System.out.println("This is  private-test4() of Sample");
    }

}
