package Inbuiltfunctions;

import java.util.function.Predicate;

    public class Mainclass {
        public static void main(String[] args) {
            System.out.println("Program starts...");
            Predicate<Integer> p1 = (Integer num )-> {
                boolean res = false;
                if(num %2 !=0)
                {
                    res = true;
                }
                return  res;
            };
            int num = 4;
            boolean res  = p1.test(num);
            System.out.println(num+"-> "+res);

            System.out.println("Program ends...");
        }
    }


