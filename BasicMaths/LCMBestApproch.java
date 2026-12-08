package BasicMaths;
import java.util.Scanner;
public class LCMBestApproch {
    static int Hcf(int a , int b){
        while(b!=0){
            int oldValueofb = b;
            b = a%b;
            a=oldValueofb;
        }
        return a;
    }
    static void main(String[]args){
       Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int hcfValue = Hcf(a ,b);
        int product = a*b;
        System.out.println("LCM: "+(product / hcfValue));
    }
}
