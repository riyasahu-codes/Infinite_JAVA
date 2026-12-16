package OOPSBasics.CONSTRUCTOR;

public class BasicInfoOfObj {
    static void main(String[] args) {
        Randomm r1 =new Randomm(4,5);
        //yaha ham deep copy of r1
        Randomm r2 = new Randomm(r1);
        // shallow copy
        Randomm r3 =r1;
    }

    //even ham methods me bhi non-primitive datatype le skte hai
    static void addnum(Randomm r){
        /// stms
    }

    // or ham method me return type bhi non-primitive le sktehai
    static Randomm add(Randomm r){
        return r;
    }
}

class Randomm {
    int x ;
    int y;

    Randomm(int x , int y){
        this.x = x;
        this.y = y;
    }

    //we can pass the non-primitive data type inside a parameter apne constructor me
    Randomm(Randomm r){
        this.x = r.x;
        this.y = r.y;
    }

}
