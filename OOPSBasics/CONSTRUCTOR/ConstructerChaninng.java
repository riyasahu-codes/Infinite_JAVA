package OOPSBasics.CONSTRUCTOR;

public class ConstructerChaninng {
    static void main(String[] args) {
        Studentt s1 = new Studentt();
        Studentt s2 = new Studentt("Riya");
        Studentt s3 = new Studentt("Jiya",12);
        Studentt s4 = new Studentt("Jiya",12,"ITI");
        Studentt s5 = new Studentt("Jiya",23,"IIT BOMBAY",102);
        s1.print();
        System.out.println();
        s2.print();
        System.out.println();
        s3.print();
        System.out.println();
        s4.print();
        System.out.println();
        s5.print();
        System.out.println();

    }

}

class Studentt{
    String name ;
    int age;
    String clg;
    int roll;

    Studentt(){
        this("Unknown");
       // this("Unknown",0,"Unknown",0);
    }

    Studentt(String name){
        this(name , 0);
       // this(name,0,"Unknown",0);
       // this.name = name;
    }

    Studentt(String name,int age){
        this(name,age,"Unknown");
       // this(name,age,"Unknown",0);
       // this.name = name ;
        //this.age = age;
    }

    Studentt(String name,int age,String clg){
        this(name ,age,clg,0);
       // this(name,age,clg,0);
       // this.name = name ;
       // this.age = age;
       // this.clg =clg;
    }

    Studentt(String name,int age,String clg,int roll){
        this.name = name ;
        this.age = age;
        this.clg =clg;
        this.roll = roll;
    }
    void print(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(clg);
        System.out.println(roll);
    }
}