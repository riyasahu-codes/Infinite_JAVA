package OOPSBasics.CONSTRUCTOR;

public class ConstructorOverloading {
    static void main(String[] args) {
        Studentss s1 = new Studentss();
        Studentss s2 = new Studentss("Riya");
        Studentss s3 = new Studentss(19);
        Studentss s4 = new Studentss("Jiya", 18);
        Studentss s5 = new Studentss(18, "Suhani");

        s1.print();
        s2.print();
        s3.print();
        s4.print();
        s5.print();


    }

}

class Studentss{
    String name;
    int age ;

    //Constructor oveloading

    Studentss(){

    }

    Studentss(String name){

        this.name = name;
    }

    Studentss(int age){
        this.age = age;
    }

    Studentss(String name , int age){
        this.name = name;
        this.age = age;
    }

    Studentss(int age , String name){
        this.age = age;
        this.name = name;
    }
    void print(){
        System.out.println(name);
        System.out.println(age);
    }

}

