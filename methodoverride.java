//.Demonstrate method overriding with a simple parent-child example.


import java.util.*;

class Parent{
  public void display()
   {
      System.out.println("Animal Class ");
   }
}
class Child extends Parent{
    public void display()
   {
      System.out.println("child Class ");
   }
}
public class methodoverride{
    public static void main(String[] args){
         Parent d=new Child();
         d.display();
    }
}