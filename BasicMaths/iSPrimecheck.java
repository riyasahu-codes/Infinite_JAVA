package BasicMaths;
import java.util.Scanner;
public class iSPrimecheck {
    static void checkPrime(int n){
        boolean isPrime = true;
        if(n<=1) isPrime = false;
        else if(n==2) isPrime = true;
        else if(n%2==0)  isPrime = false;
        for(int i=3;i*i<=n;i+=2){
            if(n%i==0){
                isPrime = false;
            }}
            System.out.println(isPrime?"Prime":"Not Prime");

    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        checkPrime(n);
    }
}
