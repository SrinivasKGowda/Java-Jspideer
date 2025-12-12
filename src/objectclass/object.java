package objectclass;

public class object {
    public static void main(String[] args) {
        object obj1 = new object();
        object obj2 = new object();
        object obj3 = obj1;
        int h1 = obj1.hashCode();
        System.out.println("h1 : "+h1);

        int h2 = obj2.hashCode();
        System.out.println("h2 :"+h2);

        int h3 = obj3.hashCode();
        System.out.println("h3 :"+h3);

        boolean r2 = obj1.equals(obj2);
        System.out.println("r2 : "+r2);

        boolean r1 = obj1.equals(obj3);
        System.out.println("r1 : "+r1);

        boolean s1 = obj1 == obj2;
        System.out.println("s1 :"+s1);

        boolean s2 = obj1 == obj3;
        System.out.println("s2 :"+s2);

       String ss1 = obj1.toString();
        System.out.println("ss1 : "+ss1);

    }
}
