package OOPSBasics.CONSTRUCTOR;

public class LaptopShell {
    static void main(String[] args) {
        Laptop s1 = new Laptop();
        Laptop s2 = new Laptop("HP Victus");
        Laptop s3 = new Laptop("Mack",8);
        Laptop s4 = new Laptop("Acer" ,16 ,256,12.5f);
        s1.print();
        s2.print();
        s3.print();
        s4.print();
    }
    }

class Laptop{
    String brand;
    int ram;
    int storage;
    float price;

    Laptop(){
        this("Unknown");
    }
    Laptop(String brand){
        this(brand ,0);
    }
    Laptop(String brand,int ram){
        this(brand , ram ,0,0.0f );
    }
    Laptop(String brand,int ram,int storage,float price){
       this.brand = brand;
       this.ram =ram;
       this.storage = storage;
       this.price = price;
    }
    void print() {
        System.out.println(brand);
        System.out.println(ram);
        System.out.println(storage);
        System.out.println(price);
        System.out.println();
    }
}
