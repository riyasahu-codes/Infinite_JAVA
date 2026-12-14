package OOPSBasics.CONSTRUCTOR;

public class DefaultConstructor {
    static void main(String[] args) {
        Student12 s1 = new Student12();
//s1.print();
        // yaha sari values null print hogi kyuki vaha initialy ek
        // default constructer bana leta hai jise call krne pr null values print hoti
    }
}


class Student {
    String name;
    String clg;
    int age;
    int rollnum;

    void print(){
        System.out.println(name);
        System.out.println(clg);
        System.out.println(age);
        System.out.println(rollnum);

    }
}