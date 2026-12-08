package BasicMaths;
import java.util.Scanner;
public class Armstrong {
    static int cunt(int n){
        int temp = n;
        int count = 0;
        while(n!=0){
            n/=10;
            count++;
        }
        return count;
    }
    static boolean checkArmstrong(int n){
        int temp = n;
        int sum = 0;
        int c = cunt(n);
        while(n!=0){
            int lastDig = n%10;
            n/=10;
            int value = (int)Math.pow(lastDig ,c);
            sum+=value;
        }
        if(sum==temp) return true;
        else return false;

    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("is num Armstrong: "+checkArmstrong(n));
    }
}
