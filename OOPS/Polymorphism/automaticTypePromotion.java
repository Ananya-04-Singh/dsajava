package OOPS.Polymorphism;
class Calculator
{
  public void add(int a){
  System.out.println("int argument");
  }
  public void add(float a){
  System.out.println("float argument");
  }
}
public class automaticTypePromotion {
  public static void main(String[] args){
     Calculator c = new Calculator();
     c.add('a');//char----> char,int
     c.add(19L);//long----> long,float,double
     //CE: no suitable method found
     c.add(10.5);//double -->double
    }
}
