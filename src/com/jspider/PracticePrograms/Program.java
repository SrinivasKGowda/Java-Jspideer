package com.jspider.PracticePrograms;

class Program {
    public static boolean test(int num) {

        int sum = 0,rem,temp = num;
        do {
            rem = num%10;
            num = num/10;
            sum =(sum*10)+rem;

        }
        while(num !=0);
        return sum == temp;
    }



class Mainclass1 {
    public static void main(String[] args) {

        System.out.println("Program starts");
        boolean res = test(153);
        System.out.println("result : "+res);
        System.out.println("Program ends");

    }
}
}