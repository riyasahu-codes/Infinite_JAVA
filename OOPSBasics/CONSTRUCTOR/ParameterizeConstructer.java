package OOPSBasics.CONSTRUCTOR;

public class ParameterizeConstructer {
    static void main(String[] args) {
        Student1 s1 = new Student1("Riya Sahu",19,123,"IIT Bombay.");
        //we pass arguments dynamically
        s1.print();
        Student1 s2 = new Student1("Ayush SHukla",20,112,"TIT BHoapl.");
        s2.print();

    }
}

class Student1{
    String name;
    int age;
    int rollnum;
    String clg;
    //parameter constructer created
    Student1(String n,int a,int r,String c){
        name = n;
        age = a;
        rollnum =r;
        clg = c;
    }
    void print(){
        System.out.println(name+" "+ age+" "+rollnum+" "+ clg);

    }

}
