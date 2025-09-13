//Create a parent class Employee and a child class Manager. Add fields and methods, then override one method.

class Employee {
    String name;
    double salary;
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
class Manager extends Employee {
    String department;
    Manager(String name, double salary, String department) {
        super(name, salary); 
        this.department = department;
    }
    void displayDetails() {
        System.out.println("Manager Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
    }
}
public class Override3 {
    public static void main(String[] args) {
        Employee e1 = new Employee("sai", 50000);
        Manager m1 = new Manager("pavan", 50000, "IT");

       System.out.println("=== Employee Details ===");
        e1.displayDetails();

        System.out.println("\n=== Manager Details ===");
        m1.displayDetails();
    }
}
