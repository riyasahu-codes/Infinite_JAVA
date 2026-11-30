package MethodCode;

public class UpdatevalueVarify {
    static void main(){
        int num =5;
        System.out.println("Inside main: "+num);
        updatevalue(num);
        System.out.println("Inside main: "+num);

    }
    static void updatevalue(int num){
        System.out.println("Inside update: "+num);
        num=50;
        System.out.println("Inside After update:"+num);
    }

}
