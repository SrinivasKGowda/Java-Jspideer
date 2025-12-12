package com.jspider.Collections.TreeSet;

import com.jspider.Collections.impl.Student;

import java.util.TreeSet;

public class TreeSetDemo
{
    public static void main(String[] args) {
        System.out.println("Program starts...");
        TreeSet<Student> ts1 = new TreeSet();

       Student s1 = new Student("A",85,103);
        Student s2 = new Student("B",52,102);
        Student s3 = new Student("C",89,101);
        Student s4 = new Student("D",99,104);
        ts1.add(s1);
        ts1.add(s2);
        ts1.add(s3);
        ts1.add(s4);
        for(Student std : ts1)
        {
            System.out.println(std);
        }

        System.out.println("Program ends...");
    }
}
