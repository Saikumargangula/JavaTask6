import java.util.*;

class Animal{
    
  public void display()
   {
      System.out.println("Animal Class ");
   }
}
class Dog extends Animal{
 Dog()  
 {
   System.out.println("Sai kumar");
  }

}
public class inheritance{
    public static void main(String[] args){
         Dog d=new Dog();
         d.display();
    }
}