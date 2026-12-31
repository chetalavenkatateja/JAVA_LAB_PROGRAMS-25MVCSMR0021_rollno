package LabPrograms.AbstractEmployee05;
abstract class Employee{
    abstract void display();
}
interface payable{
    void salary();
}
class Manager extends Employee implements payable{

    @Override
    void display() {
        System.out.println("Manager Employee");
    }

    @Override
    public void salary() {
        System.out.println("salary: 500000");
    }
}
class Developer extends Employee implements payable{

    @Override
    void display() {
        System.out.println("Developer Employee");
    }

    @Override
    public void salary() {
        System.out.println("salary: 400000");
    }
}
public class Main {
    public static void main(String[] args) {
    payable p;
    p=new Manager();
    p.salary();
    p=new Developer();
    p.salary();
    }
}
