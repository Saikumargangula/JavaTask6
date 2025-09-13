
//If both parent and child classes have a variable with the same name, how can you access the parent variable from the child class?


import java.util.*;

class Animal1{
    String name="Sai kumar";
  public void display()
  {
    System.out.print(name);
  }
  
}
class Dog1 extends Animal1{

 String name="hii";
 public void display()
  {
    System.out.print(super.name);
  }

}
public class inheritance2{
    public static void main(String[] args){
         Dog1 d=new Dog1();
         d.display();
    }
}