//Can we override a static method in Java? Show with an example.


import java.util.*;
class parent1{
    static void display()
    {
        System.out.println("parent class");
    }
}
class child1{
    static void display()
    {
        System.out.println("child class");
    }
}
public class override2{
    public static void main(String[] args)
    {
        child1 ch=new child1();
        ch.display();
    }
}