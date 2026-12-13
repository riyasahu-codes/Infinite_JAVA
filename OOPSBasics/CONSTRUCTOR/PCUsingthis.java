package OOPSBasics.CONSTRUCTOR;

public class PCUsingthis {
    static void main(String[] args) {
        Student2 s1 = new Student2("Riya",19,102);
        s1.print();

        //we can change value also...
        //s1.name = "Suhani";
        //s1.print();
    }
}

class Student2{
    String name;
    int age ;
    int rollNum;

    Student2(String name ,int age,int rollNum){
        this.name = name;
        this.age = age;
        this.rollNum = rollNum;
    }
    void print(){
        System.out.println(name+" "+ age+" "+rollNum);
    }

}
