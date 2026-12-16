package OOPSBasics.CONSTRUCTOR;
//Call by Value;
public class CallingQue {
    static void main(String[] args) {
        int x = 4;
        int y = 5;
        System.out.println(x +" , "+y);
        numadd(x,y);
        System.out.println(x +" , "+y);

    }
    static void numadd(int x,int y){
        x = x+10;
        y = y+10;
    }
}






