package OOPSBasics.CONSTRUCTOR;

public class BankAccount{
    static void main(String[] args) {
        Bank s1 = new Bank();
        Bank s2 = new Bank("Pravin Sahu");
        Bank s3 = new Bank("Mohan Nath",12374561);
        Bank s4 = new Bank("Rohan Kumar",12364571,234.534f);
        s1.print();
        s2.print();
        s3.print();
        s4.print();
    }
}
class Bank{
    String accountHolder ;
    int accountNumber;
    float balance;

    Bank(){
        this("Unknown");
    }
    Bank(String accountHolder){
        this(accountHolder,0);
    }
    Bank(String accountHolder,int accountNumber){
        this(accountHolder,accountNumber,0.0f);
    }
    Bank(String accountHolder,int accountNumber,float balance){
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance =balance;
    }
    void print(){
        System.out.println(accountHolder);
        System.out.println(accountNumber);
        System.out.println(balance);
        System.out.println();
    }
}
