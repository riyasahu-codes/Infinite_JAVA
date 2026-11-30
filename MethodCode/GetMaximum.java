package MethodCode;

public class GetMaximum {
   static int getMax(int a,int b){
        if(a>b) return a;
        else return b;
    }
    static void main(){
        System.out.println(getMax(4,2));
    }
}
