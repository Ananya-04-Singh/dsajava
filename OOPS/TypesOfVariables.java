package OOPS;
public class TypesOfVariables {
    public static void main(String[] args) {       
        class Demo {
            int instanceInt ;     // Instance variables
            String instanceString ;
            void showVariables() {
               int localInt = 20;    // Local variables
                String localString = "World";
                // Accessing both
                System.out.println("Instance Variable (int): " + instanceInt);
                System.out.println("Instance Variable (String): " + instanceString);
                System.out.println("Local Variable (int): " + localInt);
                System.out.println("Local Variable (String): " + localString);
            }
        }
        Demo demoObj = new Demo();
        demoObj.showVariables();
    }
}
