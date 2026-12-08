package BasicMaths;
import java.util.Scanner;
public class PerfectNum {
    static boolean checkPerfect(int n){
        int sum =0;
        for(int i=1;i<=n/2;i++){
            if(n%i==0) {
                sum += i;
            }
        }
        if(sum==n) return true;
        else return false;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        System.out.println("is num is Perter num: "+checkPerfect(n));
    }
}
