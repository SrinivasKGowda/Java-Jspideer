package Inbuiltfunctions;

import java.util.function.BiPredicate;

public class Mainclass1 {
    public static void main(String[] args) {
        BiPredicate<Integer,Boolean> bp = (num,flag)->
        {
            boolean res = false;
            if(num > 90 && flag == true){
                return res;
            }
            return  res;
        };
        int num = 50;
        boolean flag = true;
        boolean res = bp.test(num,flag);
        System.out.println(res);
    }
}
