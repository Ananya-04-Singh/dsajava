package OOPS.Abstraction;
//Exposing the set of services but hiding the internal implementation
abstract class Bird{   // abstract parent class
 public abstract void fly();
 public abstract void eat();
}
class Sparrow extends Bird{   //inherit Bird class
  public void fly(){
     System.out.println("Sparrow fly @short height");
    }
  public void eat(){
     System.out.println("Sparrow eat grains...");
    }
}
abstract class Eagle extends Bird{   //abstract class Eagle inherit Bird class
   
   public void fly(){
      System.out.println("Eagel fly @very very height");
    }
   public abstract void eat(); 
}
class SerpentEagle extends Eagle{  //inherit Eagle class
 public void eat(){
     System.out.println("Serpent eagel eats snakes...");
    }
}
class GoldenEagle extends Eagle{  //inherit Eagle class
   public void eat(){
      System.out.println("Golden eagel catches prey over the ocean...");
    }
}
class Crow extends Bird{  //inherit Bird class
   public void fly(){
     System.out.println("Crow fly @medium height...");
   }
   public void eat(){
     System.out.println("Crow eat grains...");
    }
}
class Sky{
  public void allowBird(Bird ref){
     ref.fly();
     ref.eat();
     System.out.println();
    }
}
public class abstractBirds {
  public static void main(String[] args) {
     Sky sky = new Sky();
     sky.allowBird(new Sparrow());
     sky.allowBird(new SerpentEagle());
     sky.allowBird(new GoldenEagle());
     sky.allowBird(new Crow());
    }
}
