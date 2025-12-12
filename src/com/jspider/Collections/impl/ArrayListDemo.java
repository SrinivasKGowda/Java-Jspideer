package com.jspider.Collections.impl;

import java.util.ArrayList;
import java.util.Vector;

public class ArrayListDemo extends Vector<Student> {


       private  static Vector<Student> studentList = new  ArrayListDemo();

        public static  void addStudent()
        {
            System.out.println("Adding students");
            Student s1 = new Student("AAA", 85, 101);
            System.out.println("Adding students succesfull");
            studentList.add(s1);
        }
        public static  void getStudentByIndex(int index)
        {
            System.out.println(studentList.get(index));
        }

        public static void getAllStudents()
        {
            for ( Student s1 : studentList)
            {
                System.out.println(s1);
            }
        }


    public static void main(String[] args) {
        System.out.println("<<Program starts>>");

       addStudent();
       getAllStudents();
       getStudentByIndex(0);


        System.out.println("<<Program ends>>");

    }
}



