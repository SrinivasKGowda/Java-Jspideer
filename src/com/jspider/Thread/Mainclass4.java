package com.jspider.Thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Mainclass4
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
        ExecutorService e1 = Executors.newSingleThreadExecutor();
        e1.submit(task1);
        e1.submit(task2);

        e1.shutdown();


        System.out.println("main ends...");
    }
}
