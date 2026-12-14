package OOPSBasics.CONSTRUCTOR;

public class Student12 {
    static void main(String[] args) {
        Studentts s1 = new Studentts("Riya",19,101);
        Studentts s2 = new Studentts("Ayush",20,102);
        Studentts s3 = new Studentts("Suhani",21,103);
        s1.print();
        System.out.println();
        s2.print();
        System.out.println();
        s3.print();
        System.out.println();

    }
}
class Studentts{
    String name;
    int age;
    int rollNumber;
    Studentts(String name,int age,int rollNumber){
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
    }
    void print(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(rollNumber);
    }
}