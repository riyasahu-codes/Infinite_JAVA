package OOPSBasics.CONSTRUCTOR;

public class ShoppingProduct {
    static void main(String[] args) {
        Shopping s1 =new Shopping();
        Shopping s2 =new Shopping("URBAN CLOTHS");
        Shopping s3 =new Shopping("WOOLEAN CLOTHES",1200);
        Shopping s4 =new Shopping("Summer CLOTHES",1500,2);
        s1.print();
        System.out.println();
        s2.print();
        System.out.println();
        s3.print();
        System.out.println();
        s4.print();
        System.out.println();
    }
}
class Shopping{
    String productName;
    int price;
    float quantity;

    Shopping(){
        this("Unknown");
    }

    Shopping(String productName){
        this(productName,0);
    }
    Shopping(String productName,int price){
        this(productName,price,0.0f);
    }
    Shopping(String productName,int price,float quantity){
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }
    void print(){
        System.out.println(productName);
        System.out.println(price);
        System.out.println(quantity);
    }
}
