package BasicMaths;
import java.util.Scanner;
public class HCF {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        // gcd(a,b) = gcd(b,a%b);
        while(b!=0){
            int oldvalueofb = b;    // b ki old valur store karenge
            b = a%b; // b ki value replace karenge a%b se
            a= oldvalueofb; // a me b ki old value assign
        }
        // jab mera b =0 ho jayega tb a ki place me hcf aa jayega
        System.out.println(a);


    }
}
