package com.jspider.java8;

 @FunctionalInterface
 interface Run1
 {
     public  void  count(int i);
 }
public class Mainclass2
{
    public static void main(String[] args) {
        System.out.println("program starts..");
        Run1 r1 = (int i)-> {
            System.out.println("This is lambda-count1(i)");
            for (int count = 1;count >= i;i++)
            {
                System.out.println(count+" ");
            }
            System.out.println();
        };

        Run1 r2 = (int i)-> {
            for (int count = i;count<=1;i--)
            {
                System.out.println("This is lambda-count(i)");
                System.out.println(count+ " ");
            }
            System.out.println();
        };
        r1.count(5);
        r2.count(5);
    }
}
