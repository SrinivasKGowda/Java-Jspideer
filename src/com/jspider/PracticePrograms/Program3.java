package com.jspider.PracticePrograms;
import  java.util.Scanner;

public class Program3
{
    public static int biToDe(int binary){
        int decimal =0,pow=1;
        while (binary!=0)
        {
            int rem = binary%10;
            decimal+=rem*pow;
            binary/=10;
            pow*=2;
        }
        return decimal;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int binary = sc.nextInt();
        System.out.println(biToDe(binary));
    }
}
