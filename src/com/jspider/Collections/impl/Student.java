package com.jspider.Collections.impl;

import java.awt.image.AbstractMultiResolutionImage;
import java.sql.Struct;

public class Student implements Comparable<Student>

{
    private String name;
    private int marks;
    private int rollNumber;

    public Student(String name, int marks, int rollNumber) {
        this.name = name;
        this.marks = marks;
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }



    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    @Override
    public int compareTo(Student s1)
    {
        String name1 = s1.name;
        String name2 = this.name;

        return name2.compareTo(name1);
    }
//    @Override
//    public int compareTo(Student s1)
//    {
//        int res = (int) (this.marks - s1.marks);
//        return res;
//    }

   // @Override
   // public int compareTo(Student s1){
   //     return this.rollNumber - s1.rollNumber;  }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                ", rollNumber=" + rollNumber +
                '}';
    }


    public static void main(String[] args) {

    }
}
