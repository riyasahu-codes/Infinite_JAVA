package OOPSBasics.CONSTRUCTOR;

public class CallingQue2 {
    static void main() {
        Random r1 = new Random(4, 5);  //calling constructor
        //printing value of x and y
        System.out.println(r1.x +" "+r1.y );  // 4,5
        //calling method and isme ham r1 pass krrhe hai
        // means r1 me jo bhi store hai vo pass(add of object)
        addnum(r1);
        System.out.println(r1.x +" "+r1.y);   // 14,15
    }

    static void addnum(Random r) {
        //yaha ye random r type ka datatype lega
        //or yaha aate h stack me ek variable store hoga jo same object ko point krega
        r.x = r.x + 10;  //14
        r.y = r.y + 10;  //15
    }
}
class Random{
    int x;
    int y;
    Random(int x , int y){
        this.x = x;
        this.y =y;
    }

}
