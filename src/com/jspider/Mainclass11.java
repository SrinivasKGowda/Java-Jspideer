package com.jspider;


class Employee extends Object {

    private  int eid;
    private   String ename;
    private double salary;
    private  int deptno;


    public Employee(int eid,String ename,double salary,int deptno){
        this.eid = eid;
        this.ename  =ename;
        this.salary = salary;
        this.deptno = deptno;
    }
    public  void setSalary(double salary)
    {
        if(salary>=0){
            this.salary = salary;
        }
    }
    public double getSalary(){
        return this.salary;
    }
    public int  geteid(){
        return this.eid;
    }

    public String getename(){
        return this.ename;
    }
    @Override
    public int hashCode(){
        return this.eid;
    }

    @Override
    public String toString(){
        return this.ename;
    }
    @Override
    public boolean  equals(Object obj){
        Employee emp = (Employee) obj;
        return emp.eid == this.eid;
    }

}
public class Mainclass11 {
    public static void main(String[] args) {
        System.out.println("program starts...");



        System.out.println("program ends...");
    }
}
