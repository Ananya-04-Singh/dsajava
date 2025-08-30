package Liveclasses.Oops;
public class constructor {
  static class dog {
     private String breed;
     private float age;
     //default constructor
    public dog(){
        super();
        breed="bulldog";
        age=8.5f;
    }
    //parameterised constructor
     public dog(String breed,float age){
        super();
        this.breed=breed;
        this.age=age;
    } 
    //getters
    public String getBreed(){
        return breed;
    }
    public float getAge(){
        return age;
    }

}
    public static void main(String[] args){
        //using parameterized constructor
        dog d1 = new dog("pug",4.5f); 
        System.out.println(d1.getBreed());
        System.out.println(d1.getAge());
        //default constructor
        dog d2 = new dog();
        System.out.println(d2.getBreed());
        System.out.println(d2.getAge());
        
    }
}
