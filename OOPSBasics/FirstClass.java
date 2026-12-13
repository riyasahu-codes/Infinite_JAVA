package OOPSBasics;

public class FirstClass {
    public static void main(String[] args){
        //creating obbject
        Student s1 = new Student();
        Student s2 = new Student();
        //Assigning value
        s1.name = "Riya";
        s1.rollNum = 101;
        s1.age = 19;
        s1.clgName = "TIT";
        s1.branch = "CYBER SECURITY";

        s2.name = "Ayush";
        s2.rollNum = 102;
        s2.age = 20;
        s2.clgName = "TIT";
        s2.branch = "COMPUTER SCIENCE";

        s1.study();
        s2.study();
        s1.printdetails();
        s2.printdetails();





    }
}
class Student{
    //characteristics
    String name;
    int rollNum;
    int age;
    String clgName;
    String branch;
    //Behaviour
    void study(){
        System.out.println("Student study.");
    }
    void attendClass(){
        System.out.println("STudent attend class.");
    }
    void printdetails(){
        System.out.println(name);
        System.out.println(rollNum);
        System.out.println(clgName);
        System.out.println(rollNum);
        System.out.println(branch);
    }

}
