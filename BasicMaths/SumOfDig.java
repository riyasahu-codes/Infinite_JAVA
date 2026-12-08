package BasicMaths;
import java.util.Scanner;
public class SumOfDig {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum =0;
        while(num!=0){
            int lastDig = num%10;
            sum+=lastDig;
            num/=10;
        }
        System.out.println(sum);
    }
}
