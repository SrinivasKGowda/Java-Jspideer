package com.jspider.WapperClass;

public class Program1
{
    public static void main(String[] args) {
        System.out.println("Program starts...");

        int x1 = 10;
        int x2 = 20;

        Integer i1 = Integer.valueOf(x1);
        Integer i2 = Integer.valueOf(x2);
        System.out.println("i1 :"+i1);
        System.out.println("i2 :"+i2);

        Integer res = i1 + i2;
        System.out.println("res : "+res);

        Integer i3 = Integer.valueOf(100);
        /*int x3 = Integer.valueOf(i3);*/
        int x3 = i3;
        int largest = Integer.max(x1,x2);
        Integer.min(x1,x2);


        String mob = "7090853724";
        if(mob.length()==10){
            System.out.println("valid mobile number");
            Long num = Long.parseLong(mob);
            System.out.println("num : "+num);

        }
        else {
            System.out.println("Invalid mobile number");
        }

        String mob1 = "709085372A";
        if(mob.length()==10){
            System.out.println("valid mobile number");
            Long num = Long.parseLong(mob1);
            System.out.println("num : "+num);

        }
        else {
            System.out.println("Invalid mobile number");
        }




        System.out.println("Program ends...");
    }
}
