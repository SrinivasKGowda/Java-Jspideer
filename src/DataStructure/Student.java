package DataStructure;

import java.util.logging.SocketHandler;

public class Student extends Object {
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

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }


    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                ", rollNumber=" + rollNumber +
                '}';
    }
}
     class  Mainclass{
    public static void main(String[] args) {
        System.out.println("Program starts..");
        Student[] slist = new Student[4];
        Student s1 = new Student("AAA",87,101);
        slist[0] = s1;
        System.out.println("s1 : "+s1);
        System.out.println("slist : "+slist);

        slist[1] = new Student("BBB",85,102);
        slist[2] = new Student("CCC",95,103);
        slist[3] = new Student("DDD",65,104);
        System.out.println("================");
        for (int i = 0;i<=slist.length-1;i++)
        {
            System.out.println(slist[i]);
        }
        System.out.println("============");
        for (Student std:slist)
        {
            System.out.println(std);
        }


        System.out.println("Program ends..");
    }
  }
