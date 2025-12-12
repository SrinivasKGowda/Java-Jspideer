package DataStructure;

import java.util.Scanner;
import java.util.logging.SocketHandler;

public class Student2 extends Object {
    private String name;
    private int marks;
    private int rollNumber;

    public Student2(String name, int marks, int rollNumber) {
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
class  Mainclass2{
    static Student2[] Slist  = new Student2[2];
    static int index  =  0;
    public static void addStudents()
    {
        if(index<= Slist.length-1)
        {
            System.out.println("ADD student");
            Scanner sc =new Scanner(System.in);
            System.out.println("Enter Student name");
            String name = sc.next();
            System.out.println("Enter Student marks");
            int marks = sc.nextInt();
            System.out.println("Enter studnet roolNo");
            int rollNo  = sc.nextInt();

            Student2 s1 = new Student2(name,marks,rollNo);
            Slist[index] = s1;
            index++;
        }
        else {
            System.out.println("ERROR : List Is Full");

        }
    }
    public static void showAllStudents()
    {
        System.out.println("------Student list------");
        for(Student2 std : Slist)
        {
            if(std!=null){
                System.out.println(std);
            }
        }
        System.out.println("------Student list------");
    }
    public  static void showStudentByIndex()
    {

    }
    public static void deleteStudents(){
        System.out.println("Delete student");
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter index");
        int index = sc.nextInt();
    }
    public static void main(String[] args) {
        System.out.println("Program starts..");
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        do{
            System.out.println("1. Add Students : ");
            System.out.println("2. delete studnet");
            System.out.println("3. View  Students : ");
            System.out.println("4. view all students");
            System.out.println("0  kye for EXIT");
            choice =  sc.nextInt();
            switch (choice)
            {
                case 1 : addStudents();

                break;
                case 2 : showAllStudents();
                break;

                case 3 : showStudentByIndex();
                break;
            }

        }
        while(choice !=0);
        System.out.println("Program ends..");
    }
}
