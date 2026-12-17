package OOPSBasics.CONSTRUCTOR;

public class QueOnMethodandCon {
    static void main(String[] args) {
        Studentses s1 = new Studentses("Shivay",18);
        s1.print();
        update(s1);
        s1.print();
    }
    static Studentses update(Studentses s){
        s.age = 21;
        return s;
    }
}
class Studentses{
    String name ;
    int age;
    Studentses(String name , int age){
        this.name = name ;
        this.age = age;
    }
    void print(){
        System.out.println(name+", "+age);
    }
}
