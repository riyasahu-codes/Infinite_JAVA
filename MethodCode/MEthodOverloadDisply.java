package MethodCode;

public class MEthodOverloadDisply {
    static void display(int a){
        System.out.println(a);
    }
    static void display(String name){
        System.out.println(name);

    }
    static void main(){
        display(13);
        display("jiya");
    }
}
