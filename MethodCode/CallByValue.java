package MethodCode;

public class CallByValue {
   static void num(int num){
   System.out.println("inside num: "+num);
   num=num*10;
      System.out.println("inside num: "+num);
}
static void main(){
      int num =5;
   System.out.println("inside main: "+num);
   num(num);
   System.out.println("inside main: "+num);
   //num(num);
   }
}
