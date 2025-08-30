package OOPS.ObjectCreation;

public class Demoo2 {
    //static blocks
    static {
        System.out.println("1st static block");
        System.out.println();
    }
    static {
        System.out.println("2nd static block");
        System.out.println();
    }
    static {
        System.out.println("3rd static block");
        System.out.println();
    }
        // Instance Blocks
    {
        System.out.println("1st instance block");
        System.out.println();
    }
    {
        System.out.println("2nd instance block");
        System.out.println();
    }
    {
        System.out.println("3rd instance block");
        System.out.println();
    }
        // Constructor
    Demoo2() {
        System.out.println("Inside constructor");
        System.out.println();
    }
    public static void main(String[] args) {
        System.out.println("Inside main");
        System.out.println();
        Demoo2 d1 = new Demoo2();
        Demoo2 d2 = new Demoo2();
        }
    }

