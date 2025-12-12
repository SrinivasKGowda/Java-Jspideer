package com.jspider.Collections;

import java.util.ArrayList;

public class BasicOpeartions
{

    public static void main(String[] args) {
        System.out.println("<<<Program starts>>>");
        ArrayList a1 = new ArrayList();
        a1.add(10);//insert operation
        a1.add(null);
        a1.add(20);
        a1.add(10);
        a1.add(null);
        a1.add(30);
        a1.add(40);

        //Read one element
        System.out.println(" element at index 5 : " +a1.get(5));

        //Read all elements
        for (int index = 0;index<=a1.size()-1;index++)
        {
            System.out.println(" elements : "+a1.get(index));
        }

        System.out.println();

        System.out.println("Before update : "+a1.get(1));
        a1.add(1,250);//update
        System.out.println("After update : "+a1.get(1));

        System.out.println();

        System.out.println("Before delete : "+a1.get(1));
        a1.remove(1);//delete
        System.out.println("after delete : "+a1.get(1));

        System.out.println();

        //search
       boolean res =  a1.contains(40);
        System.out.println("res : "+res);








        System.out.println("<<<Program ends>>>");
    }
}
