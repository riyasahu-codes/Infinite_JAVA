package OOPSBasics.CONSTRUCTOR;

public interface Book {
    static void main(String[] args) {
        Books s1 = new Books("java","james",123.5f);
        Books s2 = new Books("Pythone","Guido");
        s1.print();
        System.out.println();
        s2.print();
    }
}
class Books {
    String title;
    String authore;
    float price;
    Books(String title,String authore,float price){
        this.title = title;
        this.authore = authore;
        this.price = price;
    }
    Books(String title,String authore){
        this.title = title;
        this.authore = authore;
        this.price = 200.0f;
    }
    void print(){
        System.out.println(title);
        System.out.println(authore);
        System.out.println(price);
    }

}
