package MethodCode;

public class EvenNum {
   static String iseven(int a){
        if(a%2==0)
            return "Even";
        else{
            return "Odd";
        }
    }
    static void main(){
       System.out.println(iseven(8));
    }
}
