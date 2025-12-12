package com.jspider.Programmming;
import java.util.Arrays;

public class Pro1
{
        public static void main(String[] args) {
            int a[] = {10,20,30,40};
            int b[] = new int[a.length];
            b[0] = a[3];
            b[1] = a[2];
            b[2] = a[1];
            b[3] = a[0];
            System.out.println(Arrays.toString(b));
        }
}
/*  public static void main(String[] args) {
            int a[] = {10,20,30,40};
            int b[] = new int[a.length];
            for(int i = a.length;i>=0;i--)
            {
                b[i] = a[i];
            }
            System.out.println(Arrays.toString(b));
        }*/