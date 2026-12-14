package OOPSBasics.CONSTRUCTOR;

public class Mobile {
    static void main(String[] args) {
        Mobiles s1 = new Mobiles();
        Mobiles s2 = new Mobiles("Samsung");
        Mobiles s3 = new Mobiles("Samsung","S24");
        s1.print();
        System.out.println();
        s2.print();
        System.out.println();
        s3.print();
        System.out.println();

    }
}
class Mobiles{
    String brand;
    String model;
    int price;
    Mobiles(){
        this("Unknown");
    }
    Mobiles(String brand){
        this(brand,"Unknown");
    }
    Mobiles(String brand,String model){
        this.brand = brand;
        this.model = model;
        this.price = 200;
    }
    void print(){
        System.out.println(brand);
        System.out.println(model);
        System.out.println(price);
    }
}
