package OOPSBasics.CONSTRUCTOR;

public class Employee {
    static void main(String[] args) {
        Employees s1 = new Employees();
        Employees s2 = new Employees("Abhhijeet",12.32f);
        Employees s3 = new Employees("Nancy",12.5f,"IT Sectore");
        s1.print();
        System.out.println();
        s2.print();
        System.out.println();
        s3.print();
        System.out.println();
    }
}
class Employees{
    String name;
    float salary;
    String department;
    Employees(){
    }
    Employees(String name,float salary){
        this.name = name ;
        this.salary = salary;
    }
    Employees(String name,float salary,String department){
        this.name = name ;
        this.salary = salary;
        this.department = department;
    }
    void print(){
        System.out.println(name);
        System.out.println(salary);
        System.out.println(department);
    }

}
