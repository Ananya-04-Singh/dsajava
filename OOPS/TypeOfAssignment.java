package OOPS;

public class TypeOfAssignment {
    public static void main(String[] args) {
        class fan{
            String brand;
            float price;  }
        fan f =new fan();
        f.brand = "Usha";
        f.price = 4500.0f;
        fan g;
        g=f;  //reference type assignments
        System.out.println("before "+f.brand);
        System.out.println("before "+g.brand);
        g.brand = "Bajaj";
        System.out.println("after ammendment " + f.brand);
        System.out.println("after ammendment " + g.brand);
        int a=4000;
        int b;
        b=a; //value type assignments
        System.out.println("before "+a);
        System.out.println("before "+b);
        b=5000;
        System.out.println("after ammendment " + a);
        System.out.println("after ammendment " + b);
    }
}
