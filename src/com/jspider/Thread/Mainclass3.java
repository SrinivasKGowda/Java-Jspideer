package com.jspider.Thread;

public class Mainclass3
{
    public static void main(String[] args) {
        System.out.println("main starts...");

        Runnable task1 = () ->
        {//thread task
            int num = 5;
            System.out.println("task-1 starts..");
            for(int i =1;i<=num;i++)
            {
                System.out.print(i+" ");
            }
            System.out.println();
            System.out.println("task-1 ends..");
        };

        Runnable task2 = () ->
        {//thread task
            int num1 = 3;
            System.out.println("task-2 starts..");
            for(int i =num1;i>=1;i--)
            {
                System.out.print(i+" ");
            }
            System.out.println();
            System.out.println("task-2 ends..");
        };
        Thread t1 = new Thread(task1);
        t1.start();
        Thread t2 = new Thread(task2);


        t2.start();


        System.out.println("main ends...");
    }
}
