package OOPSBasics.CONSTRUCTOR;

public class GiveDefaultValUsingDC {
    static void main(String[] args) {
        Students s1 = new Students();
        s1.print();
      //also we can change the defaults value
      //  s1.name ="Ayush";
      //  s1.print();
    }
}

class Students{
    String name;
    int rollnum;

    Students(){
        name = "RIYA";
        rollnum = 101;
    }
    void print(){
        System.out.println(name+" "+rollnum);
    }

}
