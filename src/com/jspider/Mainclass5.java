package com.jspider;
class Student extends Object {
    int id;
    String name;
    double cgpa;

    public Student(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    @Override
    public int hashCode() {
        return this.id;
    }

    @Override
    public String toString() {
        return "id " + this.id + " Name " + this.name + "cgpa " + this.cgpa;
    }

    @Override
    public boolean equals(Object obj) {
        Student std = (Student) obj;
        return std.id == this.id;
    }
}
public class Mainclass5{
    public static void main(String[] args) {
        System.out.println("program starts..");
        Student s1 = new Student(101,"student1",8.9);
        Student s2 = new Student(102,"student2",8.0);
        Student s3 = new Student(101,"student1",8.9);

        int h1 = s1.hashCode();
        System.out.println("h1 : "+h1);

        String str1 = s1.toString();
        System.out.println("str1 : "+str1);

        System.out.println("s1 : "+s1);

        boolean b1 =  s1.equals(s2);
        System.out.println("b1 : "+b1);


        boolean b2 = s1.equals(s3);
        System.out.println("b2 :"+b2);





        System.out.println("program ends..");

    }
}